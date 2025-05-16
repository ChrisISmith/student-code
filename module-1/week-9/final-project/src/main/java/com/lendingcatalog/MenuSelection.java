package com.lendingcatalog;

import java.util.Scanner;

public class MenuSelection {

    public static void main (String[] args) {
        int userChoice;
        do {
            userChoice = MenuData();
            switch(userChoice) {
                case 1:
                    System.out.println("You have selected to search by Member Name.");
                    break;
                case 2:
                    System.out.println("You have selected to search by Item ID.");
                    break;
                case 3:
                    System.out.println("You have selected to search by Item Name.");
                    break;
                case 4:
                    System.out.println("You have selected to search by Item Producer.");
                    break;
                case 5:
                    System.out.println("You have selected to search by Item Creation Date.");
                    break;
            }
        }
        while(userChoice > 6);

    }

    public static int MenuData() {
        int selection;
        Scanner userInput = new Scanner (System.in);
        System.out.println("Catalog Search");
        System.out.println("________________________\n");
        System.out.println("1 - Search Memebers");
        System.out.println("2 - Search Item Name");
        System.out.println("3 - Search Item Producer");
        System.out.println("4 - Search Item Creation Date");
        System.out.println("5 - Exit");

        System.out.println("what can we help you find?: ");
        selection = userInput.nextInt();
        return selection;
    }
}
