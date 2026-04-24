import java.util.*;

class MathTask implements Runnable {
    int id;

    public MathTask(int id) {
        this.id = id;
    }

    public void run() {
        long sum = 0;

        for (int i = 0; i < 10_000_000; i++) {
            for (int j = 0; j < 10; j++) {
                sum += (long)i * i * i + (long)i * j;
            }
        }

        System.out.println("Thread " + id + " finished. Sum = " + sum);
    }
}

public class DynamicScaling {
    public static long runTest(int threadCount) {
        Thread[] threads = new Thread[threadCount];

        long startTime = System.currentTimeMillis();

        for (int i = 0; i < threadCount; i++){
            threads[i] = new Thread(new MathTask(i));
            threads[i].start();
        }

        for(int i = 0; i < threadCount; i++){
            try {
                threads[i].join();
            } 
            catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        long endTime = System.currentTimeMillis();

        return endTime - startTime;
    }

    public static void main(String[] args) {

        int cores = Runtime.getRuntime().availableProcessors();
        System.out.println("Available processors: " + cores);

        System.out.println("\nRunning with 1 thread...");
        long time1 = runTest(1);
        System.out.println("Execution time (1 thread): " + time1 + " ms");

        System.out.println("\nRunning with " + cores + " threads...");
        long time2 = runTest(cores);
        System.out.println("Execution time (" + cores + " threads): " + time2 + " ms");
    }
}