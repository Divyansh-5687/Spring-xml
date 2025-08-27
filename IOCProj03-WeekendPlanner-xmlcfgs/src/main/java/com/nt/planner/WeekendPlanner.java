package com.nt.planner;

import com.nt.service.DateService;

public class WeekendPlanner {
    private DateService dateService;

    // setter injection
    public void setDateService(DateService dateService) {
        this.dateService = dateService;
    }

    public void printPlan() {
        String day = dateService.getDayOfWeek();
        if(day.equalsIgnoreCase("Saturday") || day.equalsIgnoreCase("Sunday")) {
            System.out.println("It's the Weekend!");
        } else {
            System.out.println("It's a Weekday.");
        }
    }
}
