package org.services;

import org.exceptions.FailedToCreateExpenseException;
import org.models.Expense;
import org.models.RegisterExpense;
import org.models.User;
import org.utils.InputUtils;

public class RegisterExpenseService implements RegisterExpense {

    @Override
    public void register(User user) {
        //create expensed
        System.out.print("Description: ");
        String description = InputUtils.returnString();

        System.out.print("Category: ");
        String category = InputUtils.returnString();

        System.out.print("Amount: ");
        double value = InputUtils.returnDouble();
        InputUtils.returnString();

        if (!description.isBlank() && !category.isBlank() && value > 0 && Double.isFinite(value)) {
            //Expense registration with (Description, Category, Value, Monthly Limit, Current Data)
            Expense expense = new Expense(description.strip(), category.strip(), value);
            user.reduceLimitMonth(value);

            user.getExpenseRepository().addExpense(expense);
            return;
        }

        throw new FailedToCreateExpenseException("Enter a description, a category, and a positive, finite amount.");
    }
}