package com.medbook.bridge;

import java.util.concurrent.Executors;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.stream.IntStream;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.ArrayList;
import java.util.List;

class RaceLab {
    static AtomicInteger counter = new AtomicInteger();

    public static void main(String[] args) throws InterruptedException {
        ExecutorService pool = Executors.newFixedThreadPool(8);
        ArrayList<Integer> numberList = new ArrayList<>();

        List<Integer> nl = IntStream.range(0, 10_000).parallel().boxed().toList();

        for (int t = 0; t < 100; t++) {
            pool.submit(() -> {
                for (int k = 0; k < 1000; k++) {
                    RaceLab.counter.incrementAndGet();
                }
            });
        }

        pool.shutdown();
        pool.awaitTermination(1, TimeUnit.MINUTES);

        System.out.println(counter.get());
        System.out.println(nl.size());
    }
}