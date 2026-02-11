package com.jsp;

import com.jsp.config.Config;
import com.jsp.model.School;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {
    public static void main(String[] args) {

        ConfigurableApplicationContext context =
                new AnnotationConfigApplicationContext(Config.class);

        School school = context.getBean(School.class);

        System.out.println(school);
        System.out.println(school.getSchoolId());
        System.out.println(school.getSchoolName());

        context.close();
        System.out.println("Container Closed");
    }
}
