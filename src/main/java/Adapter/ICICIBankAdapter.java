package Adapter;

import Adapter.thirdparty.ICICIBankApi;

public class ICICIBankAdapter implements BankingService{

    private final ICICIBankApi iciciBankApi;

    public ICICIBankAdapter(ICICIBankApi iciciBankApi) {
        this.iciciBankApi = iciciBankApi;
    }

    @Override
    public void addBankAccount(Bank bank) {
        System.out.println("Registering bank account");
        iciciBankApi.addBankAccount(bank.name,bank.aadhaar,bank.PAN);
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
