package com.lendingcatalog;

import java.time.LocalDate;

public class Media extends Item {
    private String title;
    private String creator;
    private String createdOn;

    public Media (String id, String title, String creator, String createdOn) {
        super(id, title, creator);
        this.title = title;
        this.creator = creator;
        this.createdOn = createdOn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCreator() {
        return creator;
    }

    public void setCreator(String creator) {
        this.creator = creator;
    }

    public String getCreatedOn() {
        return createdOn;
    }

    public void setCreatedOn(String createdOn) {
        this.createdOn = createdOn;
    }

    @Override
    public boolean searchYear(int year) {
        if (LocalDate.parse(createdOn).getYear() == year) {
            return true;
        }

        return false;
    }
}
