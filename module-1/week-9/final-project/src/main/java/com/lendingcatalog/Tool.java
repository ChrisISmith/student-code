package com.lendingcatalog;

public class Tool extends Item {
    private String type;
    private String manufacturer;
    private int count;

    public Tool(String id, String type, String manufacturer, int count) {
        super(id, type, manufacturer);
        this.type = type;
        this.manufacturer = manufacturer;
        this.count = count;
    }

    @Override
    public String toString() {
        return "* " + type + System.lineSeparator()
                + " - Manufactured by: " + manufacturer + System.lineSeparator()
                + " - Count: " + count + System.lineSeparator()
                + " - Id: " + getId();
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    @Override
    public boolean searchYear(int year) {
        return false;
    }
}
