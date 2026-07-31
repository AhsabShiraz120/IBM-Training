package com.bank.mockitodemo;



public interface BankRepository {

    BankAccount findByAccountNumber(String accountNumber);

    void save(BankAccount account);

}