package com.unisearch.unisearch_backend.controller;

import com.unisearch.unisearch_backend.entity.AppUser;
import com.unisearch.unisearch_backend.entity.Role;
import com.unisearch.unisearch_backend.service.IAppUserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class RegisterController {

    private final IAppUserService appUserService;
    private final PasswordEncoder passwordEncoder;

    public RegisterController(
            IAppUserService appUserService,
            PasswordEncoder passwordEncoder) {
        this.appUserService = appUserService;
        this.passwordEncoder = passwordEncoder;
    }

    // Seuls ces champs peuvent venir du formulaire
    @InitBinder("user")
    public void initBinder(WebDataBinder binder) {
        binder.setAllowedFields("username", "email", "password");
    }

    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("user", new AppUser());
        return "register";
    }

    @PostMapping("/register")
    public String register(
            @ModelAttribute("user") AppUser user,
            Model model) {

        if (appUserService.findByUsername(user.getUsername()).isPresent()) {
            model.addAttribute("error",
                    "Ce nom d'utilisateur existe déjà.");
            return "register";
        }

        if (appUserService.findByEmail(user.getEmail()).isPresent()) {
            model.addAttribute("error",
                    "Cette adresse e-mail existe déjà.");
            return "register";
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole(Role.STUDENT);

        appUserService.save(user);

        return "redirect:/login";
    }
}