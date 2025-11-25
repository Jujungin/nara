package com.narajangteo.dashboard;

import com.narajangteo.dashboard.controller.DashboardController;

public class Application {
    public static void main(String[] args) {
        DashboardController controller = new DashboardController();
        controller.run();
    }
}
