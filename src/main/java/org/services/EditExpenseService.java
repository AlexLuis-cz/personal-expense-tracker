package org.services;

import org.exceptions.NegativeValueException;
import org.models.EditExpense;
import org.models.User;
import org.repository.ExpenseRepository;
import org.utils.InputUtils;

public class EditExpenseService implements EditExpense {

    @Override
    public void edit(User user, ExpenseRepository expenseRepository) {
        if (expenseRepository.getExpenses().isEmpty()) {
            System.out.println("No expense registered.");
            return;
        }

        expenseRepository.listExpenses(expenseRepository);
        System.out.println("-------------");

        System.out.print("which expense do you want to edit:");
        byte expenseEdit = InputUtils.returnByte();

        if (expenseEdit > expenseRepository.getExpenses().size() || expenseEdit <= 0) {
            System.out.println("Invalid value");
            return;
        }

        System.out.println("Edit:" +
                "\n0: Exit" +
                "\n1: description" +
                "\n2: category" +
                "\n3: value");

        System.out.print("Option:");
        byte option = InputUtils.returnByte();
        InputUtils.returnString();

        switch (option) {
            case 0:
                break;
            case 1:
                System.out.print("New Description:");
                String newDescription = InputUtils.returnString();
                if (newDescription.isBlank()) {
                    System.out.println("Description is empty");
                    break;
                }
                expenseRepository.getExpenses().get(expenseEdit - 1).setDescription(newDescription);
            case 2:
                System.out.print("New Category:");
                String newCategory = InputUtils.returnString();

                if (newCategory.isBlank()) {
                    System.out.println("Category is empty");
                    break;
                }

                expenseRepository.getExpenses().get(expenseEdit - 1).setCategory(newCategory);
            case 3:
                System.out.print("New Value:");
                double newValue = InputUtils.returnDouble();
                if (newValue <= 0) {
                    throw new NegativeValueException("Invalid value:negative value");
                }

                double valueDifference = expenseRepository.getExpenses().get(expenseEdit - 1).getValue() - newValue;
                user.expandLimith(valueDifference);
                expenseRepository.getExpenses().get(expenseEdit - 1).setValue(newValue);
                break;
        }
    }
}
