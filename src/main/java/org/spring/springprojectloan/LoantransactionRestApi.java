package org.spring.springprojectloan;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import java.util.Optional;

@RestController
@RequestMapping("/rest")
public class LoantransactionRestApi {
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


    // to open login page directly
        @GetMapping("/login")
        public String loginPage() {
            return "getstarted";
        }



    @PostMapping("/open")
    public String openLoantransaction(Model model, Loantransaction loan) {
        Loantransaction received = service.implementSave(loan);
        return "received";
    }

    @GetMapping("/view")
    public List<Loantransaction> readallLoantransactions() {
        return service.implementFindAll();
    }


    @GetMapping("/edit/{key}")
    public Optional<Loantransaction> readOneForEdit(@PathVariable int key) {
        Optional<Loantransaction> received = service.implementFindById(key);
        return received;
    }

    @PutMapping("/update")
    public Loantransaction updateLoantransaction(@Valid @RequestBody Loantransaction loan) {
        Loantransaction received = service.implementSave(loan);
        return received;
    }

    @DeleteMapping("/remove/{key}")
    public void removeOneViaId(@PathVariable int key) {
        service.implementDeleteById(key);
    }

    @PostMapping("/filters/amount")
    public List<Loantransaction> readAllLoantransaction(@Valid @RequestParam double start, @RequestParam double end) {
        return service.implementFindAllByLoanamountBetween(start, end);
    }

    @GetMapping("/filters/types")
    public List<Loantransaction> readAllTypes(@RequestParam String type) {
        return service.implementFindAllByLoantype(type);
    }
}
