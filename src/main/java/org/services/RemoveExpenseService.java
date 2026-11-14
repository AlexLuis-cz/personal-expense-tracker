package org.services;

import org.models.Expense;
import org.models.RemoveExpense;
import org.models.User;
import org.repository.ExpenseRepository;
import org.utils.InputUtils;
import org.view.RemoveTxt;

public class RemoveExpenseService implements RemoveExpense {

    @Override
    public void removeExpense(User user, ExpenseRepository expenseRepository) {
        if (expenseRepository.getExpenses().isEmpty()) {
            System.out.println("No expenses registered");
            return;
        }

        expenseRepository.listExpenses(expenseRepository);
        System.out.print(RemoveTxt.removeInfoTxt());
        int number = InputUtils.returnInt();

        if (number - 1 >= expenseRepository.getExpenses().size() || number < 0 || number == 0) {
            System.out.println("invalid value");
            return;
        }

        //removendo
        System.out.printf("Expense:%s removed%n", expenseRepository.getExpenses().get(number - 1).getDescription());
        expenseRepository.removeExpenseForIndex(number - 1, user);
    }
}