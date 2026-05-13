package com.smm.model;

import com.smm.types.Item;

import java.util.ArrayList;

public class Model {
    public ArrayList<Item> items;

    public Model() {
        this.items = new ArrayList<>();
    }

    public boolean addItem(Item item) {
        return this.items.add(item);
    }

    public Item removeItem(Item item) {
        int index = items.indexOf(item);
        Item itemToRemove = items.get(index);
        if (itemToRemove != null) {
            items.remove(index);
            return itemToRemove;
        } else {
            return null;
        }
    }

}
