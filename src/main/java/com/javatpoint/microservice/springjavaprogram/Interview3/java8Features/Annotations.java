package com.javatpoint.microservice.springjavaprogram.Interview3.java8Features;

import java.lang.annotation.*;

public class Annotations {
    public static void main(String args[]){
         NewAnnotationRepeatable annotation = Test.class.getAnnotation(NewAnnotationRepeatable.class);
         NewAnnotation[] annotation1 = annotation.value();
         for(NewAnnotation item : annotation1)
            System.out.println("Class Level : "+item.value());
         NewAnnotation annotation2 = Test2.class.getAnnotation(NewAnnotation.class);
         System.out.println("Interface Level : "+annotation2.value());
        NewAnnotation annotation3 = enumTest3.class.getAnnotation(NewAnnotation.class);
        System.out.println("Enum Level : "+annotation3.value());

        Class<Employee> clazz = Employee.class;
        if(clazz.isAnnotationPresent(Info.class)){
            Info info = clazz.getAnnotation(Info.class);
            System.out.println("Info Author : "+info.author());
            System.out.println("Info Version : "+info.version());
        }

    }

}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface Info {
    String author() default "Unknown";
    String version() default "0.0";
}

@Info(author = "Vinod Kumar Chandani" )
class Employee {
     public void work(){
         System.out.println("Employee is working....");
     }
}




@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@Repeatable(NewAnnotationRepeatable.class)
@interface NewAnnotation {
    String value();
}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface NewAnnotationRepeatable {
    NewAnnotation[] value();
}

@NewAnnotation("Hello")
@NewAnnotation("Laturi")
class Test {

}

@NewAnnotation("Kumar")
interface Test2 {

}

@NewAnnotation("Chandani")
enum enumTest3 {

}