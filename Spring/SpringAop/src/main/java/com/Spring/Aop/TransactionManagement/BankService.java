package com.Spring.Aop.TransactionManagement;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BankService {
    private final AccountRepository repository;   // once created do not want to change

    public BankService (AccountRepository repository){
        this.repository = repository;
    }



    @Transactional
    //transfer amount to another person
    public void transfer(Long fromId, Long toId, double Amount){
        Account from  = repository.findById(fromId).orElseThrow(() -> new RuntimeException("\"Account not found with id: \" + fromId"));
        Account to = repository.findById(toId).orElseThrow(() -> new RuntimeException("Not found"));


        //debit
        from.setBalance(from.getBalance() - Amount);

        // error
        if(Amount >1000){
            throw  new RuntimeException("Transfer limit exceeded");
        }
        //credit
        to.setBalance(to.getBalance() + Amount);

        repository.save(from);
        repository.save(to);

    }




}
