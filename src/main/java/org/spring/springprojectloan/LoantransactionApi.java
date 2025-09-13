package org.spring.springprojectloan;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


@Controller
@RequestMapping("/asure")
public class LoantransactionApi {
    @Autowired
    private LoantransactionService service;
    @PostMapping("/login")
    public String processLogin(@RequestParam String username,
                               @RequestParam String password,
                               Model model) {

        if (username.equals("admin") && password.equals("1234")) {
            // Add Loantransaction object for Thymeleaf form binding
            Loantransaction loan = new Loantransaction();
            model.addAttribute("obj", loan);

            model.addAttribute("username", username);
            return "asurehome";
        } else {
            model.addAttribute("error", "Invalid Username or Password!");
            return "getstarted";
        }
    }

    @GetMapping("/login")
    public String loginPage(Model model) {
        return "getstarted";  // templates/Login.html
    }



    @GetMapping("/new")
    public String newLoan(Model model) {
        Loantransaction loan = new Loantransaction();
        model.addAttribute("obj", loan);
        return "Introduceloan";
    }

    @PostMapping("/open")
    public String openLoantransaction(Model model, Loantransaction loan) {
        Loantransaction received = service.implementSave(loan);
        return "redirect:/asure/view";
    }

    @GetMapping("/view")
    public String readAllLoantransaction(Model model) {
        List<Loantransaction> obj = service.implementFindAll();
        model.addAttribute("loan", obj);
        return "asurehome";
    }

    @GetMapping("/edit/{key}")
    public String readOneForEdit(Model model, @PathVariable int key) {
        Optional<Loantransaction> received = service.implementFindById(key);
        if (received.isPresent()) {
            model.addAttribute("obj", received.get());
            return "update";
        }
        return "redirect:/asure/view";
    }
    @GetMapping("/remove/{key}")
    public String removeOneViaId(@PathVariable int key){
        service.implementDeleteById(key);
        return "redirect:/asure/view";
    }
    @GetMapping("/shortlist")
    public String shortlist(){
        return "filters";
    }
    @PostMapping("/filters/amount")
    public String readAllLoantransaction(Model model, @RequestParam double start, @RequestParam double end){
        List<Loantransaction> obj = service.implementFindAllByLoanamountBetween(start, end);
        model.addAttribute("loan",obj);
        return "asurehome";
    }
    @GetMapping("/filters/types")
    public String readAllTypes(Model model,@RequestParam String search) {
        List<Loantransaction> obj = service.implementFindAllByLoantype(search);
        model.addAttribute("loan", obj);
        return "asurehome";
    }

}

