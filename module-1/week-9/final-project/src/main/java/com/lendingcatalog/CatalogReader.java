package com.lendingcatalog;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.time.DateTimeException;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.Set;
import java.util.HashSet;


public class CatalogReader {

    // Scanner for all user input. Don't create additional Scanners with System.in
    private final Scanner userInput = new Scanner(System.in);
    public LocalDateTime today;

    public Set<Item> bookLog = new HashSet<Item>();
    public Set<Item> movieLog = new HashSet<Item>();
    public Set<Item> toolLog = new HashSet<Item>();

    public static void main(String[] args) {

    }

    public Map<String,List<Item>> populateMap() {  // creates teh map of members and their items 


        // set file to search
        String path = "src/main/resources/members.dat";  // file to read from
        String logPath = "src/main/resources/logs/log.dat";
        File logFile = new File(logPath);
        File catalogFile = new File(path);  // create file object for catalog members
        Map<String, List<Item>> catalogMap = new HashMap<String, List<Item>>();  // create catalog map
        List<Item> memberItems = new ArrayList<Item>();
        List<String> booklist = new ArrayList<>();






        // read the member file
        try (Scanner fileInput = new Scanner(catalogFile); PrintWriter logWriter = new PrintWriter(logFile);) {
            while (fileInput.hasNextLine()) {  //while there are more members loop through
                String catalogEntry = fileInput.nextLine();   // read the line
                String[] memberName = catalogEntry.split("\\|");  // break up the line to get the member name
                String memberFullName = memberName[0] + " " + memberName[1];  // create teh full member name
                String itemPath = "src/main/resources/" + memberName[2];  // get the item file associated with the member
                File itemFile = new File(itemPath);  // create the file object for the item file

                try (Scanner itemFileInput = new Scanner(itemFile)) {  // open the item file
                    while (itemFileInput.hasNextLine()) {  // read through the item file while there are more line
                        String itemEntry = itemFileInput.nextLine();  // read a specific item
                        String id = UUID.randomUUID().toString();  //  create an id number for each item in the catalog

                        // check for the different item types
                        if (itemEntry.contains("book")) {  //  if item is a book create a new book object
                            String[] itemInfo = itemEntry.split("\\|");
                            Book book = new Book(id, itemInfo[1], itemInfo[2], itemInfo[3]);
                            memberItems.add(book);  // adds a book item to the memberItems list
                            if (bookLog.contains(book.getItemName())) {
                                continue;
                            } else {
                                bookLog.add(book);
                            }


                        } else if (itemEntry.contains("movie")) {  //  if item is a movie create a new movie object
                            String[] itemInfo = itemEntry.split("\\|");
                            Movie movie = new Movie(id, itemInfo[1], itemInfo[2], itemInfo[3]);
                            memberItems.add(movie);   // adds a movie item to the memberItems list
                            if (movieLog.contains(movie.getItemName())) {
                                continue;
                            } else {
                                movieLog.add(movie);
                            }

                        } else if (itemEntry.contains("tool")) {  //  if item is a tool create a new tool object
                            String[] itemInfo = itemEntry.split("\\|");
                            Tool tool = new Tool(id, itemInfo[1], itemInfo[2], Integer.parseInt(itemInfo[3]));
                            memberItems.add(tool);  // adds a tool item to the memberItems list
                            if (toolLog.contains(tool.getItemName())) {
                                continue;
                            } else {
                                toolLog.add(tool);
                            }
                        }

                        logWriter.println(memberItems.getLast());

                        //  write to the log file
                    }
                }
                catalogMap.put(memberFullName, memberItems);  // add a member and the list of items to the map
            }

        } catch (FileNotFoundException e) {
            // Could not find the file at teh specified path.
            System.out.println("The file was not found: " + catalogFile.getAbsolutePath());


        }
        return catalogMap;
    }


    public void Createlogs() {

        String bookLogPath = "src/main/resources/logs/book-" + today + ".log";  // book log file
        String movieLogPath = "src/main/resources/logs/movie-" + today + ".log";  // movie log file
        String toolLogPath = "src/main/resources/logs/tool-" + today + ".log";  // tool log
        File bookFile = new File(bookLogPath);  // create file object for book-log.dat
        File movieFile = new File(movieLogPath);  // create file object for movie-log.dat
        File toolFile = new File(toolLogPath);  // create file object for tool-log.dat

        try (PrintWriter bookLogWriter = new PrintWriter(bookFile);
             PrintWriter movieLogWriter = new PrintWriter(movieFile);
             PrintWriter toolLogWriter = new PrintWriter(toolFile);) {
            for (Item bookItem : bookLog) {
                LocalDateTime DateTime = null;
                bookLogWriter.println("Book created on " + today);
                bookLogWriter.println(bookItem);
            }
            for (Item movieItem : movieLog) {
                LocalDateTime DateTime = null;
                movieLogWriter.println("Movie created on " + today);
                movieLogWriter.println(movieItem);
            }
            for (Item toolItem : toolLog) {
                LocalDateTime DateTime = null;
                toolLogWriter.println("Tool created on " + today);
                toolLogWriter.println(toolItem);
            }

        }catch (FileNotFoundException e) {
            // Could not find the file at the specified path.
            System.out.println("The file was not found: " + bookFile.getAbsolutePath());
        }
    }
}
