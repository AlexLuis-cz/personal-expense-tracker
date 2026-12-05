package org.models;

import org.repository.ExpenseRepository;

public class User {

    private String email;
    private String password;
    private ExpenseRepository expenseRepository;
    private ExpenseMeter expenseMeter;
    private double limitMonth;
    private final double ORIGINALLIMIT;

    public User(String email, String password, double limitMonth) {
        this.email = email;
        this.password = password;

        this.limitMonth = limitMonth;
        this.ORIGINALLIMIT = limitMonth;

        expenseMeter = ExpenseMeter.SAVE;
        this.expenseRepository = new ExpenseRepository();
    }

    //Getters
    public ExpenseRepository getExpenseRepository() {
        return expenseRepository;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return this.password;
    }

    //Setters
    public void reduceLimitMonth(double expenseValue) {
        this.limitMonth -= expenseValue;
        this.expenseMeter = ExpenseMeter.value(this.limitMonth, ORIGINALLIMIT);
    }

    public void expandLimith(double expenseValueRemoved) {
        this.limitMonth += expenseValueRemoved;
        this.expenseMeter = ExpenseMeter.value(this.limitMonth, ORIGINALLIMIT);
    }

    @Override
    public String toString() {
        return String.format(
                "Email: %s%n" +
                        "Budget status: %s%n" +
                        "Remaining budget: %.2f%n" +
                        "Total spent: %.2f%n", this.email, this.expenseMeter, this.limitMonth, (this.ORIGINALLIMIT - this.limitMonth)
        );
    }
}
