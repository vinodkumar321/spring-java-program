package com.javatpoint.microservice.springjavaprogram.Interview3.java8Features.Lambda;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class LambdaExpression {
    // concise way to represent one method Interface using an expression
    public static void main(String args[]) {
        List<String> list = Arrays.asList("Java", "SpringBoot", "Hibernate");
        list.forEach(e -> System
                .out.println(e));
        // stateful lambda
        AtomicInteger counter = new AtomicInteger(0);
        list.forEach(
                e -> System.out.println(e + "-" + counter.getAndIncrement())
        );

        Thread thread = new Thread(() -> {
            System.out.println("Thread using lambda expression");
        });

        Thread thread2 = new Thread(new Runnable() {
            @Override
            public void run() {
                System.out.println("Thread without lambda");
            }
        });

        thread.start();
        thread2.start();


        Stream<String> stream = Stream.of("Vinod", "Kumar", "Chandani");
        List<String> list2 = stream.collect(Collectors.toList());
        Stream<String> stream2 = Stream.of("Vinod", "Kumar", "Chandani");
        Set<String> set = stream2.collect(Collectors.toSet());
        Stream<String> stream3 = Stream.of("Vinod", "Kumar", "Chandani","Chandani");
        Map<String, Integer> map = stream3.collect(Collectors.toMap(
                e -> e,
                v -> 1,
                Integer::sum
        ));
        System.out.println(map);
        Stream<String> stream4 = Stream.of("Vinod", "Kumar", "Chandani","Chandani");
        Map<String, Long> map2 = stream4.collect(Collectors.groupingBy(s -> s,Collectors.counting()));
        System.out.println(map2);

        Optional<String> str = Optional.of("Vinod Kumar");
        Optional<String> str2 = Optional.empty();
        Optional<String> str3 = Optional.ofNullable("Vinod Kumar");
        Optional<String> str4 = Optional.ofNullable(null);

        str.ifPresent(s -> System.out.println(s));
        str2.ifPresentOrElse(s -> System.out.println(s),
                new Runnable() {
                    @Override
                    public void run() {
                        System.out.println("Empty String");
                    }
                }
        );
        str3.ifPresent(s -> System.out.println(s));
        str4.ifPresentOrElse(s -> System.out.println(s),
                new Runnable() {
                    @Override
                    public void run() {
                        System.out.println("Empty String");
                    }
                });

    }
}
