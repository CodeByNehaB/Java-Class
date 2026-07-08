package com.Spring.Aop.TransactionManagement;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/bank")
public class BankController {
    private final BankService service;

    public BankController(BankService service){
        this.service = service;
    }
    @PostMapping("/transfer")
    public String transfer(@RequestParam Long from, @RequestParam Long to, @RequestParam double amount){
        service.transfer(from, to, amount);
        return "Transfer successfully completed";
    }
}
