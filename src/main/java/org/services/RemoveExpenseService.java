package org.services;

import org.models.RemoveExpense;
import org.models.User;
import org.repository.ExpenseRepository;
import org.utils.InputUtils;
import org.view.RemoveTxt;

public class RemoveExpenseService implements RemoveExpense {

    @Override
    public void removeExpense(User user) {
        ExpenseRepository expenseRepository = user.getExpenseRepository();

        if (expenseRepository.getExpensesList().isEmpty()) {
            System.out.println("No expenses have been recorded.");
            return;
        }

        expenseRepository.listExpenses(expenseRepository);
        System.out.print(RemoveTxt.removeInfoTxt());

        int expenseNumber = InputUtils.returnInt();
        expenseNumber--;

        if (expenseNumber >= expenseRepository.getExpensesList().size() || expenseNumber <= 0) {
            throw new IllegalArgumentException("Invalid expense number.");
        }

        //removendo
        System.out.printf("Expense removed: %s%n", expenseRepository.getExpensesList().get(expenseNumber).getDescription());
        expenseRepository.removeExpenseForIndex(expenseNumber, user);
    }
}