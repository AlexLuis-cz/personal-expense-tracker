package org.models;

public enum ExpenseMeter {
    DANGER,
    ALERT,
    SAVE;

    public static ExpenseMeter value(double limitNow, double originalLimit) {

        if (limitNow >= (originalLimit / 2)) {
            return SAVE;
        }

        if (limitNow < originalLimit && limitNow > 0) {
            return ALERT;
        }

        if (limitNow <= 0) {
            return DANGER;
        }
        return null;
    }
}