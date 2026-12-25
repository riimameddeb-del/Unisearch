package com.unisearch.unisearch_backend.controller;

import com.unisearch.unisearch_backend.entity.Document;
import com.unisearch.unisearch_backend.service.DocumentIndexingService;
import com.unisearch.unisearch_backend.service.IDocumentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final IDocumentService documentService;
    private final DocumentIndexingService indexingService;

    public AdminController(IDocumentService documentService,
                           DocumentIndexingService indexingService) {
        this.documentService = documentService;
        this.indexingService = indexingService;
    }

    @GetMapping
    public String admin(Model model) {
        model.addAttribute("documents", documentService.findAll());
        return "admin";
    }

    @PostMapping("/documents/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes flash) {
        try {
            documentService.deleteById(id);
            flash.addFlashAttribute("success", "Document supprimé.");
        } catch (RuntimeException e) {
            flash.addFlashAttribute("error", "La suppression a échoué.");
        }
        return "redirect:/admin";
    }

    @PostMapping("/documents/{id}/reindex")
    public String reindex(@PathVariable Long id, RedirectAttributes flash) {
        try {
            Document document = documentService.findById(id).orElseThrow();
            var response = indexingService.processPdf(document.getFilePath(), document);

            if (response.getTokens() == null || response.getTokens().isEmpty()) {
                flash.addFlashAttribute("error", "Aucun texte à indexer.");
            } else {
                flash.addFlashAttribute("success", "Document réindexé.");
            }
        } catch (Exception e) {
            flash.addFlashAttribute("error", "La réindexation a échoué.");
        }
        return "redirect:/admin";
    }
}