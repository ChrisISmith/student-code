package com.lendingcatalog.util;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Scanner;

public class SystemInOutConsole implements BasicConsole {
    private final Scanner scanner = new Scanner(System.in);

    @Override
    public void displayMessage(String messageToPrint) {
        System.out.println(messageToPrint);
    }

    @Override
    public void pauseOutput() {

    }

    @Override
    public void printMessage(String message) {

    }

    @Override
    public void printErrorMessage(String message) {

    }

    @Override
    public void printDivider() {

    }

    @Override
    public void printBanner(String message) {

    }

    @Override
    public void printBulletedItems(String[] items) {

    }

    @Override
    public String getMenuSelection(String[] options) {
        return null;
    }

    @Override
    public String getMenuSelection(String[] options, boolean allowNullResponse) {
        return null;
    }

    @Override
    public Integer getMenuSelectionIndex(String[] options, boolean allowNullResponse) {
        return null;
    }

    @Override
    public String promptForString(String prompt) {
        return null;
    }

    @Override
    public boolean promptForYesNo(String prompt) {
        return false;
    }

    @Override
    public Integer promptForInteger(String prompt) {
        return null;
    }

    @Override
    public Double promptForDouble(String prompt) {
        return null;
    }

    @Override
    public BigDecimal promptForBigDecimal(String prompt) {
        return null;
    }

    @Override
    public LocalDate promptForLocalDate(String prompt) {
        return null;
    }

    @Override
    public int readIntFromPrompt(String prompt) {
        System.out.print(prompt);
        String menuInput = scanner.nextLine();  // accept a menu choice from the user

        return Integer.parseInt(menuInput);  // return the menu option
    }

    @Override
    public String readStringFromPrompt(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();  // accept a search input from the user


    }








}
