package com.techelevator;

public class Visa extends CreditCard {

    @Override
    public void validate() throws CreditCardValidationException {
        super.validate();
        // Visa numbers always begin with '4'.
        if (getNumber().charAt(0) != '4') {
            throw new CreditCardValidationException("'" + getNumber() + "' - Invalid MasterCard card number, must begin with '4'.");
        }
    }
}
