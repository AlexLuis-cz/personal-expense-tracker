package org.repository;

import org.models.Expense;
import org.models.User;

import java.util.ArrayList;
import java.util.List;

public final class ExpenseRepository {
    private final List<Expense> expenses = new ArrayList<Expense>();

    //Add
    public void addExpense(Expense expense) {
        this.expenses.add(expense);
    }

    //Getters
    public List<Expense> getExpensesList() {
        return expenses;
    }

    public void listExpenses(ExpenseRepository expenseRepository) {
        int counter = 0;

        if (expenseRepository.expenses.isEmpty()) {
            System.out.println("No expenses have been recorded.");
            return;
        }

        System.out.println("-------");
        System.out.println("Expenses:");
        for (Expense expense : expenseRepository.getExpensesList()) {
            System.out.println(++counter + ". " + expense);
        }

        Expense mostExpense = mostExpenseSearch(expenseRepository);
        System.out.print("Largest expense: ");
        System.out.println(mostExpense);
    }

    private Expense mostExpenseSearch(ExpenseRepository expenseRepository) {
        Expense mostExpense = expenseRepository.expenses.get(0);

        for (Expense expense : expenseRepository.getExpensesList()) {
            if (expense.getValue() > mostExpense.getValue()) {
                mostExpense = expense;
            }

        }
        return mostExpense;
    }

    public void removeExpenseForIndex(int index, User user) {
        user.expandLimith(this.expenses.get(index).getValue());
        this.expenses.remove(index);
    }
}