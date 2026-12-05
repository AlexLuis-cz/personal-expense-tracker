package org.view;

public class Menu {

    public String menuList() {
        return """     
                ----------------------------
                0: Exit\
                
                1: Register an expense\
                
                2: Remove an expense\
                
                3: Show expenses\
                
                4: Edit an expense\
                
                5: Show monthly budget\
                
                6: Log out
                ----------------------------
                Option: """;
    }
}
