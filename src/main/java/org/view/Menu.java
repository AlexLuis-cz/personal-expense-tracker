package org.view;

import org.utils.InputUtils;

public class Menu {

    public static byte menuList() {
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

        return InputUtils.returnByte();
    }
}
