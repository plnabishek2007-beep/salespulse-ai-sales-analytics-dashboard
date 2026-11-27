package com.abishek.salesanalytics.controller;

import com.abishek.salesanalytics.entity.User;
import com.abishek.salesanalytics.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {
    private final UserRepository users; private final PasswordEncoder encoder;
    public AuthController(UserRepository users,PasswordEncoder encoder){this.users=users;this.encoder=encoder;}
    @GetMapping("/login") public String login(){return "login";}
    @GetMapping("/register") public String register(Model model){model.addAttribute("user",new User());return "register";}
    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("user") User user,BindingResult br){
        if(br.hasErrors()) return "register";
        if(users.findByEmail(user.getEmail()).isPresent()){br.rejectValue("email","duplicate","Email already registered");return "register";}
        user.setPassword(encoder.encode(user.getPassword())); user.setRole(User.Role.USER); users.save(user);
        return "redirect:/login?registered";
    }
}
