package com.abishek.salesanalytics.controller;

import com.abishek.salesanalytics.entity.Sale;
import com.abishek.salesanalytics.repository.SaleRepository;
import com.abishek.salesanalytics.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class SalesController {
    private final SaleRepository sales; private final UserRepository users;
    public SalesController(SaleRepository sales,UserRepository users){this.sales=sales;this.users=users;}
    @GetMapping("/sales")
    public String list(Model model){model.addAttribute("sales",sales.findAll());return "sales";}
    @GetMapping("/sales/new")
    public String createForm(Model model){model.addAttribute("sale",new Sale());model.addAttribute("users",users.findAll());return "sale-form";}
    @PostMapping("/sales")
    public String create(@Valid @ModelAttribute("sale") Sale sale,BindingResult br,Model model){
        if(br.hasErrors()){model.addAttribute("users",users.findAll());return "sale-form";}
        sales.save(sale); return "redirect:/sales";
    }
    @GetMapping("/sales/{id}/edit")
    public String edit(@PathVariable Long id,Model model){
        model.addAttribute("sale",sales.findById(id).orElseThrow());
        model.addAttribute("users",users.findAll());return "sale-form";
    }
    @PostMapping("/sales/{id}")
    public String update(@PathVariable Long id,@Valid @ModelAttribute("sale") Sale sale,BindingResult br,Model model){
        if(br.hasErrors()){model.addAttribute("users",users.findAll());return "sale-form";}
        sale.setId(id);sales.save(sale);return "redirect:/sales";
    }
    @PostMapping("/sales/{id}/delete")
    public String delete(@PathVariable Long id){sales.deleteById(id);return "redirect:/sales";}
}
