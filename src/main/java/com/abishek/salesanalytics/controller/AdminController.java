package com.abishek.salesanalytics.controller;

import com.abishek.salesanalytics.entity.User;
import com.abishek.salesanalytics.repository.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller @RequestMapping("/admin") @PreAuthorize("hasRole('ADMIN')")
public class AdminController {
    private final UserRepository users; private final SalesTargetRepository targets;
    public AdminController(UserRepository users,SalesTargetRepository targets){this.users=users;this.targets=targets;}
    @GetMapping public String panel(Model model){model.addAttribute("users",users.findAll());model.addAttribute("targets",targets.findAll());return "admin";}
    @PostMapping("/users/{id}/active")
    public String toggle(@PathVariable Long id){
        User u=users.findById(id).orElseThrow();u.setActive(!u.isActive());users.save(u);return "redirect:/admin";
    }
}
