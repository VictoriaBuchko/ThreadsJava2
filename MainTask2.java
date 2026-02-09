package tasks;
import java.util.Scanner;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

public class MainTask2 {
    public static void main(String[] args) throws InterruptedException  {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введіть розмір масиву: ");
        int size = scanner.nextInt();

        int[] array = new int[size];

        System.out.println("Введіть елементи масиву:");
        for (int i = 0; i < size; i++) {
            array[i] = scanner.nextInt();
        }

        Callable<Integer> sumTask = () -> {
            int sum = 0;
            for (int value : array) {
                sum += value;
            }
            return sum;
        };

        Callable<Double> avgTask = () -> {
            int sum = 0;
            for (int value : array) {
                sum += value;
            }
            return (double) sum / array.length;
        };


        FutureTask<Integer> sumFuture = new FutureTask<>(sumTask);
        FutureTask<Double> avgFuture = new FutureTask<>(avgTask);

        new Thread(sumFuture).start();
        new Thread(avgFuture).start();

        try {
            int sumResult = sumFuture.get();
            double avgResult = avgFuture.get();

            System.out.println("Сума елементів масиву: " + sumResult);
            System.out.println("Середнє арифметичне: " + avgResult);

        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }
    }
}
