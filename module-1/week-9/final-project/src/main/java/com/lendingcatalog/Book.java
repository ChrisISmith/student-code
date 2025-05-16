package com.lendingcatalog;

import java.time.LocalDate;

public class Book extends Media{
    private String author;
    private String publishDate;

    public String getPublishDate() {
        return publishDate;
    }

    public String getAuthor() {
        return author;
    }

    public Book(String id, String title, String author, String publishDate){
        super(id, title, author, publishDate);
        this.author = author;
        this.publishDate = publishDate;
    }

    @Override  // Book print out
    public String toString() {
        return "* " + getTitle() + System.lineSeparator()
                + " - Written By: " + author + System.lineSeparator()
                + " - Published: " + publishDate + System.lineSeparator()
                + " - Id: " + getId();
    }
}
