package org.controller;

import org.exceptions.FailedToCreateExpenseException;
import org.exceptions.FailedToEditExpenseException;
import org.exceptions.UserCreateException;
import org.exceptions.UserNotFoundedException;
import org.models.User;
import org.repository.ExpenseRepository;
import org.services.AuthService;
import org.services.EditExpenseService;
import org.services.RegisterExpenseService;
import org.services.RemoveExpenseService;
import org.utils.InputUtils;
import org.view.AuthViewer;
import org.view.LoginCreateViewer;
import org.view.Menu;

public class MenuController {
    private final RegisterExpenseService REGISTEREXPENSESERVICE = new RegisterExpenseService();
    private final RemoveExpenseService REMOVEEXPENSESERVICE = new RemoveExpenseService();
    private final AuthService AUTHSERVICE = new AuthService();
    private final ExpenseRepository EXPENSEREPOSITORY = new ExpenseRepository();
    private final EditExpenseService EDITEXPENSESERVICE = new EditExpenseService();
    private final Menu MENU = new Menu();

    public void menuAuth(String welcome) {
        String emailUser;
        String passwordUser;
        User user;

        while (true) {
            System.out.println(welcome);
            LoginCreateViewer.printMenuAccount();
            byte optionAuth = InputUtils.returnByte();

            if (optionAuth == 0) break;

            try {
                InputUtils.returnString();
                switch (optionAuth) {
                    case 1:
                        AuthViewer.loginViewer("Email: ");
                        emailUser = InputUtils.returnString();

                        AuthViewer.createViewer("Password: ");
                        passwordUser = InputUtils.returnString();

                        user = AUTHSERVICE.loginAccount(emailUser, passwordUser);
                        menu(user);
                        break;
                    case 2:
                        AuthViewer.createViewer("Email: ");
                        emailUser = InputUtils.returnString();
                        AuthService.verifyEmail(emailUser);

                        AuthViewer.createViewer("Password: ");
                        passwordUser = InputUtils.returnString();
                        AuthService.verifyPassword(passwordUser);

                        AuthViewer.limitMonthViewer();
                        double limitMonth = InputUtils.returnDouble();

                        if (!Double.isFinite(limitMonth) || limitMonth <= 0)
                            throw new IllegalArgumentException("The monthly limit must be a positive, finite number.");

                        user = AUTHSERVICE.createAccount(emailUser, passwordUser, limitMonth);
                        menu(user);
                        break;
                    default:
                        System.out.printf("Invalid menu option.%n");
                        break;
                }
            } catch (IllegalArgumentException | UserCreateException | UserNotFoundedException e) {
                System.out.println(e.getMessage());
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
            }
        }
        System.out.print("See you later!");
    }

    private void menu(User user) {
        byte optionMenu;

        while (true) {
            System.out.print(MENU.menuList());
            optionMenu = InputUtils.returnByte();

            try {
                switch (optionMenu) {
                    case 0:
                        System.exit(0);
                        break;
                    case 1:
                        InputUtils.returnString();
                        REGISTEREXPENSESERVICE.register(user);
                        break;
                    case 2:
                        REMOVEEXPENSESERVICE.removeExpense(user);
                        break;
                    case 3:
                        EXPENSEREPOSITORY.listExpenses(user.getExpenseRepository());
                        break;
                    case 4:
                        EDITEXPENSESERVICE.edit(user);
                        break;
                    case 5:
                        System.out.print(user);
                        break;
                    case 6:
                        InputUtils.returnString();
                        return;
                    default:
                        System.out.printf("Invalid menu option.%n");
                        break;
                }
            } catch (FailedToCreateExpenseException | IllegalArgumentException | FailedToEditExpenseException e) {
                System.out.println(e.getMessage());
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
            }
        }
    }
}