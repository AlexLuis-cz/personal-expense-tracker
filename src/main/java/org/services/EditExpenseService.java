package org.services;

import org.exceptions.FailedToEditExpenseException;
import org.models.EditExpense;
import org.models.User;
import org.repository.ExpenseRepository;
import org.utils.InputUtils;

public class EditExpenseService implements EditExpense {

    public void edit(User user) {
        ExpenseRepository expenseRepository = user.getExpenseRepository();

        if (expenseRepository.getExpensesList().isEmpty()) {
            System.out.println("No expenses have been recorded.");
            return;
        }

        expenseRepository.listExpenses(expenseRepository);
        System.out.println("-------------");

        System.out.print("Enter the number of the expense to edit: ");
        int expenseEditNumber = InputUtils.returnByte();
        --expenseEditNumber;

        if (expenseEditNumber >= expenseRepository.getExpensesList().size() || expenseEditNumber < 0) {
            throw new IllegalArgumentException("Invalid expense number.");
        }

        System.out.println("""
                Edit:
                0: Cancel
                1: Description
                2: Category
                3: Amount""");

        System.out.print("Option: ");

        byte option = InputUtils.returnByte();
        InputUtils.returnString();

        switch (option) {
            case 0:
                break;
            case 1:
                editDescription(expenseRepository, expenseEditNumber);
                break;
            case 2:
                editCategory(expenseRepository, expenseEditNumber);
                break;
            case 3:
                editValueExpense(user, expenseRepository, expenseEditNumber);
                break;
        }
    }

    @Override
    public void editDescription(ExpenseRepository expenseRepository, int expenseEditNumber) {
        System.out.print("New description: ");
        String newDescription = InputUtils.returnString();
        if (newDescription.isBlank()) {
            throw new FailedToEditExpenseException("The description cannot be blank.");
        }

        expenseRepository.getExpensesList().get(expenseEditNumber).setDescription(newDescription);
    }

    @Override
    public void editCategory(ExpenseRepository expenseRepository, int expenseEditNumber) {
        System.out.print("New category: ");
        String newCategory = InputUtils.returnString();

        if (newCategory.isBlank()) {
            throw new FailedToEditExpenseException("The category cannot be blank.");
        }

        expenseRepository.getExpensesList().get(expenseEditNumber).setCategory(newCategory);
    }

    @Override
    public void editValueExpense(User user, ExpenseRepository expenseRepository, int expenseEditNumber) {
        System.out.print("New amount: ");
        double newValue = InputUtils.returnDouble();
        if (!Double.isFinite(newValue) || newValue <= 0) {
            throw new IllegalArgumentException("Enter a positive, finite amount.");
        }

        double valueDifference = expenseRepository.getExpensesList().get(expenseEditNumber).getValue() - newValue;
        user.expandLimith(valueDifference);
        expenseRepository.getExpensesList().get(expenseEditNumber).setValue(newValue);
    }
}
