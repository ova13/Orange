package com.context;

import com.pages.*;

public class TestContext {
    public static LoginPage login;
    public static AdminPage admin;
    public static PIMpage pim;
    

    public static void initPages() {
        login = new LoginPage();
        admin = new AdminPage();
        pim = new PIMpage();
        
    }
}
