package com.lendingcatalog;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class CatalogController {

    private final CatalogView view;
    private Map<String, List<Item>> fullCatalog;

    public LocalDate today;

    private CatalogController(CatalogView view) {
        this.view = view;
    }

    public void run() {
        CatalogReader catalog = new CatalogReader();
        fullCatalog = catalog.populateMap();

        while (true) {
            int chosenMenuOption = view.displayMainMenu();

            view.displayMessage("You have chosen option " + chosenMenuOption);

            if (chosenMenuOption == 1) {
                displayFullCatalog();

            } else if (chosenMenuOption == 2) {
                searchMember();

            } else if (chosenMenuOption == 3) {
                searchItem();
            } else if (chosenMenuOption == 4) {
                searchCreator();
            } else if (chosenMenuOption == 5) {
                searchCreationDate();
            } else if (chosenMenuOption == 6) {
                viewLog();
            } else if (chosenMenuOption == 7) {
                view.displayMessage("Goodbye");
                System.exit(0);
            }
        }

    }

    private void viewLog() {  // menu option 6
        String itemLog = view.viewLog();
        if ((itemLog != "book") && (itemLog != "movie") && (itemLog != "tool")) {

            view.notFound();  //  if not found say so
        }


        String itemLogPath = "src/main/resources/logs/" +itemLog + "-" + today + ".log";;  // path to the chosen log
        File itemLogFile = new File(itemLogPath);  // create file object for book-log.dat

        try (Scanner logData = new Scanner(itemLogFile)) {
            while (logData.hasNextLine()) {  //while there are more members loop through
                String entry = logData.nextLine();
                view.displayMessage(entry);
            }

        } catch (FileNotFoundException e) {
            // Could not find the file at teh specified path.
            System.out.println("The file was not found: " + itemLogFile.getAbsolutePath());
        }

    }

    private void displayFullCatalog() {  // menu option 1
        view.displayFullCatalog();
        for(Map.Entry<String, List<Item>> entry : fullCatalog.entrySet()) {  // cycle through the keys
            for (Item singleEntry : entry.getValue()) {  // cycle through the entries in the lists
                view.displayMessage(String.valueOf(singleEntry));  // print each entry in the catalog}
            }
        }
    }

    private void searchMember() {  // menu option 2
        String memberSearch = view.searchMember();  // get member to search

        if (fullCatalog.containsKey(memberSearch)) {  // compair search term to the map keys
            view.displayMessage(memberSearch);  // if teh search matches print the member name
            for (Item singleEntry : fullCatalog.get(memberSearch)) {  // cycle through the entries in the lists
                view.displayMessage(String.valueOf(singleEntry));  // print each entry in the catalog}
            }

        } else {
            view.notFound();  //  if not found say so
        }
    }

    private void searchItem() {  // menu option 3
        boolean hasTrigger = false;  // create a trigger to confirm search finds something
        String itemSearch = view.searchItem();  // get an item search word
        for(Map.Entry<String, List<Item>> entry : fullCatalog.entrySet()) {  // cycle through the keys
            for (Item singleEntry : entry.getValue()) {  // cycle through the entries in the lists
                if (singleEntry.getItemName().toUpperCase().contains(itemSearch.toUpperCase())) {  // if search word matches
                    view.displayMessage(String.valueOf(singleEntry));  // print each entry in the catalog w/ matching itemName}
                    hasTrigger = true;  // confirm a match was found
                }
            }
        }
        if (hasTrigger == false) {  // if no search results display not found
            view.notFound();  //  if not found say so
        }

    }

    private void searchCreator() {  // menu option 4
        boolean hasTrigger = false;  // create a trigger to confirm search finds something
        String creatorSearch = view.searchCreator();  // get a creator search word
        for(Map.Entry<String, List<Item>> entry : fullCatalog.entrySet()) {  // cycle through the keys
            for (Item singleEntry : entry.getValue()) {  // cycle through the entries in the lists
                if (singleEntry.getItemProducer().toUpperCase().contains(creatorSearch.toUpperCase())) {  // if search matches
                    view.displayMessage(String.valueOf(singleEntry));  // print each entry in the catalog w/ matching itemName}
                    hasTrigger = true;  // confirm a match was found
                }
            }
        }
        if (hasTrigger == false) {  // if no search results display not found
            view.notFound();  //  if not found say so

        }
    }

    private void searchCreationDate() {  // menu option 5
        boolean hasTrigger = false;  // create a trigger to confirm search finds something
        String searchDate = view.searchCreationDate();  // get a search year
        for(Map.Entry<String, List<Item>> entry : fullCatalog.entrySet()) {  // cycle through the keys
            for (Item singleEntry : entry.getValue()) {  // cycle through the entries in the lists

                if (singleEntry.searchYear(Integer.parseInt(searchDate))) {  // if search matches
                    view.displayMessage(String.valueOf(singleEntry));  // print each entry in the catalog w/ matching itemName}
                    hasTrigger = true;  // confirm a match was found
                }
            }
        }
        if (hasTrigger == false) {  // if no search results display not found
            view.notFound();  //  if not found say so

        }
    }


}

