package Adapter;

import Adapter.thirdparty.ICICIBankApi;
import Adapter.thirdparty.YesBankApi;

public class Main {
    public static void main(String[] args) {
        YesBankAdapter yesBankAdapter = new YesBankAdapter(new YesBankApi());

        PhonePe phonePe = new PhonePe(yesBankAdapter);
        phonePe.createBankAccount();
    }
}
