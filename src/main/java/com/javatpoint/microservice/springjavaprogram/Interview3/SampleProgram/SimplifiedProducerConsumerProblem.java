package com.javatpoint.microservice.springjavaprogram.Interview3.SampleProgram;

public class SimplifiedProducerConsumerProblem {
    public static void main(String args[]){
        ProducerConsumerExample example = new ProducerConsumerExample(false);

        Thread producer = new Thread(() -> {
            for(int i = 1; i <= 5; i++){
                try {
                    example.produce(i);
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        Thread consumer = new Thread(() -> {
            for(int i = 1; i <= 5; i++){
                try {
                    example.consume();
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        producer.start();
        consumer.start();

    }
}

class ProducerConsumerExample {
    private int val;
    private boolean available;

    public ProducerConsumerExample(boolean available) {
        this.available = available;
    }

    public int getVal() {
        return val;
    }

    public void setVal(int val) {
        this.val = val;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public synchronized void produce(int val) throws InterruptedException {
        while(isAvailable()){
            wait();
        }
        this.setVal(val);
        this.setAvailable(true);
        System.out.println("Produced : "+val);
        notify();
    }

    public synchronized void consume() throws InterruptedException{
        while(!isAvailable()){
            wait();
        }
        int val = this.getVal();
        this.setAvailable(false);
        System.out.println("Consumed : "+val);
        notify();
    }

}
