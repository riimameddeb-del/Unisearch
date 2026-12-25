package com.unisearch.unisearch_backend.service;

import com.unisearch.unisearch_backend.dto.PythonRequestDTO;
import com.unisearch.unisearch_backend.dto.PythonResponseDTO;
import com.unisearch.unisearch_backend.dto.SearchResultDTO;
import com.unisearch.unisearch_backend.entity.Document;
import com.unisearch.unisearch_backend.entity.Posting;
import com.unisearch.unisearch_backend.repository.PostingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
public class InvertedIndexServiceImpl implements IInvertedIndexService {

    private final PostingRepository postingRepository;
    private final IPythonService pythonService;

    public InvertedIndexServiceImpl(
            PostingRepository postingRepository,
            IPythonService pythonService) {

        this.postingRepository = postingRepository;
        this.pythonService = pythonService;
    }

    @Override
    public List<Document> searchByTerm(String term) {

        return postingRepository.findByTerm_Value(term)
                .stream()
                .map(Posting::getDocument)
                .distinct()
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<SearchResultDTO> search(String query) {

        // 1. Prétraiter la requête comme les documents
        PythonResponseDTO response =
                pythonService.preprocessText(new PythonRequestDTO(query));

        List<String> tokens = response.getTokens();

        if (tokens == null || tokens.isEmpty()) {
            return List.of();
        }

        Map<String, Integer> queryTf = new HashMap<>();
        for (String token : tokens) {
            queryTf.merge(token, 1, Integer::sum);
        }

        // 2. Calculer DF (par terme) et N (documents indexés)
        List<Posting> postings = postingRepository.findAll();

        Map<String, Integer> df = new HashMap<>();
        Set<Long> documentIds = new HashSet<>();

        for (Posting posting : postings) {
            df.merge(posting.getTerm().getValue(), 1, Integer::sum);
            documentIds.add(posting.getDocument().getId());
        }

        int totalDocuments = documentIds.size();

        Map<String, Double> idf = new HashMap<>();
        df.forEach((term, count) -> idf.put(
                term,
                Math.log((totalDocuments + 1.0) / (count + 1.0)) + 1.0));

        // 3. Norme du vecteur requête (termes connus de l'index)
        double queryNorm = 0.0;

        for (Map.Entry<String, Integer> entry : queryTf.entrySet()) {
            if (idf.containsKey(entry.getKey())) {
                double weight = entry.getValue() * idf.get(entry.getKey());
                queryNorm += weight * weight;
            }
        }

        if (queryNorm == 0.0) {
            return List.of();
        }

        // 4. Produit scalaire et normes des documents
        Map<Long, Double> dotProducts = new HashMap<>();
        Map<Long, Double> documentNorms = new HashMap<>();
        Map<Long, Document> documents = new HashMap<>();

        for (Posting posting : postings) {

            String term = posting.getTerm().getValue();
            Document document = posting.getDocument();
            double weight = posting.getFrequency() * idf.get(term);

            // La norme utilise TOUS les termes du document
            documentNorms.merge(document.getId(), weight * weight, Double::sum);

            if (queryTf.containsKey(term)) {
                double queryWeight = queryTf.get(term) * idf.get(term);
                dotProducts.merge(
                        document.getId(), weight * queryWeight, Double::sum);
                documents.put(document.getId(), document);
            }
        }

        // 5. Similarité cosinus et classement décroissant
        double queryLength = Math.sqrt(queryNorm);

        return documents.values()
                .stream()
                .map(d -> new SearchResultDTO(
                        d.getId(),
                        d.getTitle(),
                        d.getDescription(),
                        d.getFilePath(),
                        dotProducts.get(d.getId())
                                / (queryLength
                                * Math.sqrt(documentNorms.get(d.getId())))))
                .sorted(Comparator.comparing(
                        SearchResultDTO::getScore
                ).reversed())
                .toList();
    }
}