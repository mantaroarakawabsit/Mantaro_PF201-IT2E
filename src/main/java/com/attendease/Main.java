package com.attendease;

import com.attendease.dao.DatabaseConnection;
import com.attendease.dao.UserDao;
import com.attendease.ui.MainMenu;

/**
 * Application entry point.
 */
public class Main {
    public static void main(String[] args) {
        DatabaseConnection.initialize();
        new UserDao().seedAdmin();
        new MainMenu().start();
    }
}
