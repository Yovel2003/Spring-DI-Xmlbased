package com.jspiders.dependency_injection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.jspiders.dependency_injection.dto.Car;
import com.jspiders.dependency_injection.dto.Hospital;


public class App {
    public static void main(String[] args) {
    	ApplicationContext context=new ClassPathXmlApplicationContext("META-INF/beans.xml");
    	System.out.println("ioc contaner created\n");
    	Car bean1 = context.getBean("car1",Car.class);
    	System.out.println(bean1);
//    	
//    	ApplicationContext context2=new ClassPathXmlApplicationContext("META-INF/beans.xml");
//    	System.out.println("ioc contaner created\n");
//    	Hospital bean2= context2.getBean("hospital",Hospital.class);
//    	
//    	System.out.println(bean2);
    	
    	
    }
}
