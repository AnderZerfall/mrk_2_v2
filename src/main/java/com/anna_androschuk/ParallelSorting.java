package com.anna_androschuk;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

// Запропонуйте програму, в якій для двомірного числового масиву виконується сортування
//елементів по кожному рядку в порядку зростання. Для сортування елементів у рядках
//використати окремі потоки.


public class ParallelSorting {
    private static final int[][] testArray = new int[][] {
            {3, 4, 6, 7, 2},
            {1, 7, 9, 2, 8},
            {3, 0, 6, 5, 4}
    };

    public static void perform() {
        try {
            System.out.println("Before");
            print();

            int poolSize = Math.min(testArray.length, Runtime.getRuntime().availableProcessors());
            ExecutorService executor = Executors.newFixedThreadPool(poolSize);

            List<Callable<Void>> tasks = new ArrayList<>();

            for (int[] row : testArray) {
                tasks.add(() -> {
                    Arrays.sort(row);
                    return null;
                });
            }

            executor.invokeAll(tasks);
            executor.shutdown();
        } catch (InterruptedException exception) {
            System.err.println("Unable to finish sorting the array. " + exception.getMessage());
        }

        System.out.println("\nAfter");

        // Expected result:
        // 2 3 4 6 7
        // 1 2 7 8 9
        // 0 3 4 5 6

        print();
    }

    private static void print() {
        for (int[] row : ParallelSorting.testArray) {

            for (int number : row) {
                System.out.print(number);
                System.out.print(" ");
            }

            System.out.println(" ");
        }
    }
}
