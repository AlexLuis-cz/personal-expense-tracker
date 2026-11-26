package org.controller;

import org.exceptions.FailedToCreateExpenseException;
import org.exceptions.NegativeValueException;
import org.models.User;
import org.repository.ExpenseRepository;
import org.services.AuthService;
import org.services.EditExpenseService;
import org.services.RegisterExpenseService;
import org.services.RemoveExpenseService;
import org.utils.InputUtils;
import org.view.Menu;

public class MenuController {
    private final RegisterExpenseService registerExpenseService = new RegisterExpenseService();
    private final RemoveExpenseService removeExpenseService = new RemoveExpenseService();
    private final AuthService AuthService = new AuthService();
    private final ExpenseRepository expenseRepository = new ExpenseRepository();
    private final EditExpenseService editExpenseService = new EditExpenseService();
    private final Menu menu = new Menu();

    public void menuAuth() {
        try {
            User user = AuthService.createAccount();
            menu(user);
        } catch (NegativeValueException e) {
            System.out.println(e.getMessage());
            menuAuth();
        }
    }

    public void menu(User user) {
        byte optionMenu = 1;
        while (optionMenu != 0) {
            optionMenu = menu.menuList();

            try {
                switch (optionMenu) {
                    case 0:
                        break;
                    case 1:
                        InputUtils.returnString();
                        registerExpenseService.register(user);
                        break;
                    case 2:
                        removeExpenseService.removeExpense(user, user.getExpenseRepository());
                        break;
                    case 3:
                        expenseRepository.listExpenses(user.getExpenseRepository());
                        break;
                    case 4:
                        editExpenseService.edit(user, user.getExpenseRepository());
                        break;
                    case 5:
                        System.out.print(user);
                        break;
                    default:
                        System.out.printf("invalid value%n");
                        break;
                }
            } catch (FailedToCreateExpenseException | NegativeValueException e) {
                System.out.println(e.getMessage());
            } catch (Exception e) {
                System.out.println("unknown error:" + e.getMessage());
            }
        }
    }
}