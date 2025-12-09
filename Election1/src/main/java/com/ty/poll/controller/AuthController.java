package com.ty.poll.controller;

import com.ty.poll.repository.UserRepository;
import com.ty.poll.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    private final UserService userService;
    private final UserRepository userRepository;

    public AuthController(UserService userService, UserRepository userRepository){
        this.userService = userService;
        this.userRepository = userRepository;
    }

    @GetMapping("/register")
    public String registerForm() {
        return "register";
    }

    @PostMapping("/register")
    public String register(String username, String password, Model model){
        if (userRepository.findByUsername(username).isPresent()){
            model.addAttribute("error", "Username exists");
            return "register";
        }
        userService.registerUser(username, password);
        return "redirect:/login?registered=true";
    }

    @GetMapping("/login")
    public String loginPage(Model model){
        model.addAttribute("target", "user");
        return "login";
    }

    @GetMapping("/admin/login")
    public String adminLoginPage(Model model){
        model.addAttribute("target", "admin");
        return "admin-login";
    }
}
