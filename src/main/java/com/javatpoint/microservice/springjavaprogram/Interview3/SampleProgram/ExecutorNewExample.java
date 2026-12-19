package com.javatpoint.microservice.springjavaprogram.Interview3.SampleProgram;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;

public class ExecutorNewExample {
    public static void main(String args[]) {
        ExecutorService service = Executors.newFixedThreadPool(3);
        for(int  i = 1; i <= 5; i++){
            Integer taskid = i;
            service.execute( () ->  {
                System.out.println("TaskId : "+taskid+" , Executed by Thread : "+Thread.currentThread().getName());
            });

        }
        service.shutdown();
    }
}
