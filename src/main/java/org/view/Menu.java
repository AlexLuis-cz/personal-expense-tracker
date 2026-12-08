package org.view;

import java.util.Locale;
import java.util.ResourceBundle;

public class Menu {
    private final static ResourceBundle RESOURCE_BUNDLE = ResourceBundle.getBundle("messages", Locale.getDefault());

    public static String menuList() {
        return RESOURCE_BUNDLE.getString("menu");
    }

    public static String welcomeMessage() {
        return RESOURCE_BUNDLE.getString("welcome");
    }
}
