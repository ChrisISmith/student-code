package com.lendingcatalog;

public abstract class Item {
    private String id;
    private String itemName;
    private String itemProducer;

    public Item(String id, String itemName, String itemProducer) {
        this.id = id;
        this.itemName = itemName;
        this.itemProducer = itemProducer;
    }

    public String getId() { return id; }



    public String getItemName() {
        return itemName;
    }



    public String getItemProducer() {
        return itemProducer;
    }


    public abstract boolean searchYear(int year);


}
