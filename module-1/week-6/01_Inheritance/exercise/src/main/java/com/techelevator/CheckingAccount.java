package com.techelevator;

public class CheckingAccount extends BankAccount {
    @Override
    public int withdraw(int amountToWithdraw) {
        if (amountToWithdraw <= 0){
            return getBalance();
        }

        int postWithdraw = getBalance() - amountToWithdraw;

        if (postWithdraw > -100) {  // confirm withdraw will not put account over -100
            super.withdraw(amountToWithdraw);

            if (getBalance() < 0) {
                super.withdraw(10);  // withdraw value from the account and apply an overdraft fee
            }
        }
        return getBalance();
    }

    public CheckingAccount(String accountHolderName, String accountNumber) {
        super(accountHolderName, accountNumber);
    }

    public CheckingAccount(String accountHolderName, String accountNumber, int balance) {
        super(accountHolderName, accountNumber, balance);
    }
}
