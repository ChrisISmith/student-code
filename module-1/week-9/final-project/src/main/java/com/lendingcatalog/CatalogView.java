package com.lendingcatalog;

import com.lendingcatalog.util.BasicConsole;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
public class CatalogView {
    private final BasicConsole console;

    public CatalogView(BasicConsole console) {
        this.console = console;
    }

    public void displayMessage(String messageToPrint) {
        console.displayMessage(messageToPrint);
    }
    public int displayMainMenu() {  // create the main menu

        console.displayMessage("Welcome to the Member Share Catalog");  // display the menu options
        console.displayMessage("-----------------------------------");
        console.displayMessage("1 - view full catalog");
        console.displayMessage("2 - Search by Member");
        console.displayMessage("3 - Search by catalog item");
        console.displayMessage("4 - Search by item creator");
        console.displayMessage("5 - Search by item creation date");
        console.displayMessage("6 - View the item log");
        console.displayMessage("7 - Exit");

        return console.readIntFromPrompt("Please make a selection.: ");


    }

    public void displayFullCatalog() {

    }

    public String searchMember() {
        String memberToSearch = console.readStringFromPrompt("Enter Member name to search. (case sensitive): ");  // ask for member to search
        return memberToSearch;



    }

    public String searchItem() {
        String itemToSearch = console.readStringFromPrompt("Enter Item name to search.: ");
        return itemToSearch;


    }

    public String searchCreator() {
        String creatorToSearch = console.readStringFromPrompt("Enter item Creator name to search.: ");
        return creatorToSearch;


    }

    public String searchCreationDate() {
        String dateToSearch = console.readStringFromPrompt("Enter item Creation Year to search. (yyyy): ");
        return dateToSearch;

    }

    public String viewLog() {
        String logName = console.readStringFromPrompt("Enter the Log you wish to view. book, movie, or tool: ");
        return logName;
    }

    public void notFound() {
        console.displayMessage("--No Matching Items--");
    }
}
