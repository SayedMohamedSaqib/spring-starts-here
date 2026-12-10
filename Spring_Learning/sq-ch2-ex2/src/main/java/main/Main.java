package main;

import config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        // Create a Spring IoC Container instance and pass ProjectConfig class to create a bean from the method in it
        var context = new AnnotationConfigApplicationContext(ProjectConfig.class);

        // get the object managed by IoC Container
        Parrot p = context.getBean(Parrot.class);
        System.out.println(p.getName());

        String s = context.getBean(String.class);
        System.out.println(s);

        Integer n = context.getBean(Integer.class);
        System.out.println(n);



    }
}