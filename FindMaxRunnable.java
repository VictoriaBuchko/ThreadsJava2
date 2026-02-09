package tasks;

public class FindMaxRunnable implements Runnable {
    private int[] array;
    private int result;

    public FindMaxRunnable(int[] array) {
        this.array = array;
        this.result = array[0];
    }

    public int getResult() {
        return result;
    }

    @Override
    public void run() {
        for (int num : array) {
            if (num > result) {
                result = num;
            }
        }
    }
}