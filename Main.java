package tasks;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws InterruptedException {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть розмір масиву: ");
        int size = scanner.nextInt();
        int[] array = new int[size];

        System.out.println("Введіть елементи масиву:");
        for (int i = 0; i < size; i++) {
            System.out.print("Елемент " + (i + 1) + ": ");
            array[i] = scanner.nextInt();
        }
        FindMaxRunnable maxRunnable = new FindMaxRunnable(array);
        FindMinRunnable minRunnable = new FindMinRunnable(array);

        Thread maxThread = new Thread(maxRunnable);
        Thread minThread = new Thread(minRunnable);

        maxThread.start();
        minThread.start();

        maxThread.join();
        minThread.join();

        int max = maxRunnable.getResult();
        int min = minRunnable.getResult();
        System.out.println("Макс: " + max);
        System.out.println("Мін: " + min);
    }
}
