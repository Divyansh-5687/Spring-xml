package com.nt.test;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import com.nt.planner.WeekendPlanner;

public class SetterInjectionTest {
    public static void main(String[] args) {
        ApplicationContext ctx =
                new ClassPathXmlApplicationContext("com/nt/cfgs/ApplicationContext.xml");

        WeekendPlanner planner = ctx.getBean("weekendPlanner", WeekendPlanner.class);
        planner.printPlan();
    }
}


