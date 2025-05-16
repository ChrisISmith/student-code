package com.lendingcatalog;

import java.time.LocalDate;

public class Movie extends Media {
    private String director;
    private String releaseDate;


    public Movie (String id, String title, String director, String releaseDate){
        super(id, title, director, releaseDate);
        this.director = director;
        this.releaseDate = releaseDate;
    }

    @Override
    public String toString() {
        return "* " + getTitle() + System.lineSeparator()
                + " - Directed By: " + director + System.lineSeparator()
                + " - Released: " + releaseDate + System.lineSeparator()
                + " - Id: " + getId();
    }

}
