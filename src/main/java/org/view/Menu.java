package org.view;

import org.services.LanguageService;
import org.utils.InputUtils;

import java.util.Locale;

public class Menu {
    private final Locale LOCALE = LanguageService.menuLanguage();

    public byte menuList() {

        if (LOCALE.getLanguage().equals("en-us")) {
            System.out.print(
                    """     
                            ----------------------------
                            0: Exit\
                            
                            1: register expense\
                            
                            2: Remove expense\
                            
                            3: Show expenses\
                            
                            4: Edit expense\
                            
                            5: Show limit
                            ----------------------------
                            Option:""");

        } else {
            System.out.print(
                    """     
                            ----------------------------
                            0: Sair\
                            
                            1: registrar despesa\
                            
                            2: remover despesa\
                            
                            3: mostrar despesas\
                            
                            4: editar despesas\
                            
                            5: mostrar limite
                            ----------------------------
                            opção:""");
        }
        return InputUtils.returnByte();
    }
}
