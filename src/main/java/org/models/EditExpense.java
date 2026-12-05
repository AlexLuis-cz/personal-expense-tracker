package org.models;

import org.repository.ExpenseRepository;

public interface EditExpense {

    void editCategory(ExpenseRepository expenseRepository, int expenseEditNumber);

    void editDescription(ExpenseRepository expenseRepository, int expenseEditNumber);

    void editValueExpense(User user, ExpenseRepository expenseRepository, int expenseEditNumber);
}
