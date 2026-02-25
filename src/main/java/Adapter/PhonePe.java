package Adapter;

public class PhonePe {

     private final BankingService bankingService;

    public PhonePe(BankingService bankingService) {
        this.bankingService = bankingService;
    }

    void createBankAccount(){
        Bank bank = new Bank();
        bank.name = "Santhosh";
        bank.PAN = "MANGOCassandra";
        bank.aadhaar = "234567889";

        bankingService.addBankAccount(bank);
    }
    void listBankAccounts(){

    }

    void transferMoney(){

    }
}
