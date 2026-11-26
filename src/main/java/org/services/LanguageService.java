package org.services;

import org.utils.InputUtils;

import java.util.Locale;

public class LanguageService {

    public static Locale menuLanguage() {
        System.out.print("""
                Language:
                1:Pt-BR
                2:en-US
                Option:""");
        byte opc = InputUtils.returnByte();

        switch (opc) {
            case 1:
                return new Locale("pt-BR");
            case 2:
                return new Locale("en-US");
            default:
                return menuLanguage();
        }
    }
}
