package Adapter;

import Adapter.thirdparty.YesBankApi;

//Adapter class
public class YesBankAdapter implements BankingService{

    private final YesBankApi yesBankApi;

    public YesBankAdapter(YesBankApi yesBankApi) {
        this.yesBankApi = yesBankApi;
    }

    @Override
    public void addBankAccount(Bank bank) {
        System.out.printf("Calling Yes Bank API for registering bank account %s",bank.name);
        yesBankApi.registerBankAccount(bank.type,bank.name,bank.PAN,bank.DOB,bank.fatherName);
    }

    @Override
    public boolean pay(double amount, String account) {
        return false;
    }

    @Override
    public double checkBalance() {
        return 0;
    }
}
