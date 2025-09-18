/**
 * Лабораторна робота №1.
 * Тема: Основи Java. Об'єктно-орієнтований підхід.
 *
 * Завдання: визначити, які числа серед перших N чисел Фібоначчі є простими.
 *
 * @author Roman
 * @version 1.0
 */

import java.util.Scanner;

/**
 * Клас, що описує число Фібоначчі.
 */
class FibonacciNumber {
    private int index;      // номер числа
    private long value;     // значення числа

    /**
     * Конструктор класу FibonacciNumber.
     * @param index номер числа у послідовності
     * @param value значення числа
     */
    public FibonacciNumber(int index, long value) {
        this.index = index;
        this.value = value;
    }

    /**
     * Отримати індекс числа.
     * @return index
     */
    public int getIndex() {
        return index;
    }

    /**
     * Отримати значення числа.
     * @return value
     */
    public long getValue() {
        return value;
    }

    /**
     * Перевіряє, чи є число простим.
     * @return true, якщо просте, false – інакше
     */
    public boolean isPrime() {
        if (value < 2) return false;
        for (int i = 2; i <= Math.sqrt(value); i++) {
            if (value % i == 0) return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "F(" + index + ") = " + value;
    }
}

/**
 * Головний клас програми.
 */
public class Main {

    /**
     * Обчислює n-те число Фібоначчі.
     * @param n номер числа
     * @return значення числа Фібоначчі
     */
    public static long fibonacci(int n) {
        if (n <= 1) return n;
        long a = 0, b = 1, c = 0;
        for (int i = 2; i <= n; i++) {
            c = a + b;
            a = b;
            b = c;
        }
        return b;
    }

    /**
     * Точка входу у програму.
     * @param args аргументи командного рядка
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N;

        if (args.length > 0) {
            N = Integer.parseInt(args[0]);  // зчитування з командного рядка
        } else {
            System.out.print("Введіть кількість перших чисел Фібоначчі (N): ");
            N = sc.nextInt();               // введення з клавіатури
        }

        FibonacciNumber[] numbers = new FibonacciNumber[N];

        System.out.println("\nПерші " + N + " чисел Фібоначчі:");
        for (int i = 0; i < N; i++) {
            long value = fibonacci(i);
            numbers[i] = new FibonacciNumber(i, value);
            System.out.print(numbers[i] + "  ");
        }

        System.out.println("\n\nПрості числа серед них:");
        for (FibonacciNumber num : numbers) {
            if (num.isPrime()) {
                System.out.println(num);
            }
        }
    }
}
