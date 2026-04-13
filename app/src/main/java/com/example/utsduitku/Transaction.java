package com.example.utsduitku;

public class Transaction {
    private String title, type, date;
    private int amount;

    public Transaction(String title, String type, int amount, String date) {
        this.title = title;
        this.type = type;
        this.amount = amount;
        this.date = date;
    }

    public String getTitle() { return title; }
    public String getType() { return type; }
    public int getAmount() { return amount; }
    public String getDate() { return date; }
}