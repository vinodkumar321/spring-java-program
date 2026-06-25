package com.javatpoint.microservice.springjavaprogram.Interview3.SampleProgram;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class AdvancedProducerConsumer {
    public static void main(String args[]){
        BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(3);
        Thread producer = new Thread(() -> {
            Boolean val;
            for(int i = 1; i <= 5; i++){
                try {
                    // queue.put(i); -- blocks if queue is full
                    val = queue.offer(i);
                    if(val){
                        System.out.println("Produced "+i);
                    }else{
                        System.out.println("Queue is Full");
                    }
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        Thread consumer = new Thread(() -> {
            Integer val;
            for(int i = 1; i <=5 ; i++){
                try {
                    // queue.take(); -- blocks if queue is empty
                    val = queue.poll();
                    if(val != null){
                        System.out.println("Consumed : "+val);
                    }else{
                        System.out.println("Queue is Empty");
                    }

                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        producer.start();
        consumer.start();
    }
}
