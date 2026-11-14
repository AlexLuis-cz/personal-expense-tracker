package org.models;

import org.repository.ExpenseRepository;

public interface EditExpense {

    void edit(User user, ExpenseRepository expenseRepository);
}
