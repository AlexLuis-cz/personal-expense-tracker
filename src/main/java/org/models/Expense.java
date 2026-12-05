package org.models;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Expense {
    private String description;
    private String category;
    private double value;
    private final String DATE;

    public Expense(String description, String category, double value) {
        this.description = description;
        this.category = category;
        this.value = value;

        //create expense date
        SimpleDateFormat datePattern = new SimpleDateFormat("dd/MM/yyyy 'at' HH:mm");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(datePattern.toPattern());
        this.DATE = LocalDateTime.now().format(formatter);
    }

    //Getters
    public String getDescription() {
        return description;
    }

    public double getValue() {
        return value;
    }

    //Setters
    public void setDescription(String description) {
        this.description = description;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setValue(double value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return String.format("Description: %s | Category: %s | Amount: R$ %.2f | Date: %s", this.description, this.category, this.value, DATE);
    }
}
