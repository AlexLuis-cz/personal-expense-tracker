package org.models;

import org.repository.ExpenseRepository;

public interface RemoveExpense {

    void removeExpense(User user, ExpenseRepository expenseRepository);
}
