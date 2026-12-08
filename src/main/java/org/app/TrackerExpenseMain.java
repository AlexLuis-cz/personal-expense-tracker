package org.app;

import org.controller.MenuController;
import org.view.Menu;

public class TrackerExpenseMain {
    public static void main(String[] args) {
        System.out.print(Menu.welcomeMessage());
        MenuController menuController = new MenuController();
        menuController.menuAuth();
    }
}
