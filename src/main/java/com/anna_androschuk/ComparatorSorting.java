package com.anna_androschuk;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

//Запропонуйте програму, в якій на основі стандартної колекції створюється список заданого
//розміру. Список заповнюється числами, які задовольняють таким критеріям: у представленні
//числа не менше чотирьох цифр, і сума всіх цифр є числом непарним. Відсортуйте список у
//порядку спадання значень елементів, при цьому при порівнянні елементів слід враховувати
//лише передостанню цифру в представленні числа. Для порівняння елементів списку
//використайте об’єкт-компаратор.

public class ComparatorSorting {
    private final static int TARGET_SIZE = 10;
    private final static List<Integer>  numbers = new ArrayList<>();
    private final static Comparator<Integer> comparator = (num1, num2) -> {
        int penultimateDigit1 = (Math.abs(num1) / 10) % 10;
        int penultimateDigit2 = (Math.abs(num2) / 10) % 10;

        return Integer.compare(penultimateDigit2, penultimateDigit1);
    };

    private static void  createArray() {
        Random random = new Random();

        while (numbers.size() < TARGET_SIZE) {
            int num = random.nextInt(90000) + 1000;

            if (isDigitSumOdd(num)) {
                numbers.add(num);
            }
        }
    }

    public static void sort() {
        createArray();

        System.out.println("Before: ");
        printListWithDetails();

        numbers.sort(comparator);

        System.out.println("\nAfter: ");
        printListWithDetails();
    }

    private static boolean isDigitSumOdd(int number) {
        int sum = 0;

        while (number > 0) {
            sum += number % 10;
            number /= 10;
        }

        return sum % 2 != 0;
    }

    private static void printListWithDetails() {
        for (int num : ComparatorSorting.numbers) {
            int sum = 0;
            int temp = num;

            while (temp > 0) {
                sum += temp % 10;
                temp /= 10;
            }

            int penultimate = (num / 10) % 10;
            System.out.printf("Number: %-6d, Sum: %-2d, Last digit: %d\n", num, sum, penultimate);
        }
    }
}
