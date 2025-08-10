package com.healthcare;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
        AppointmentSer service = context.getBean("appointmentService", AppointmentSer.class);

        String result1 = service.book("DOC101", "2025-04-10");
        System.out.println(result1);  // Should print: Appointment confirmed

        String result2 = service.book("DOC101", "2025-04-15");
        System.out.println(result2);  // Should print: Doctor not available
    }
}
