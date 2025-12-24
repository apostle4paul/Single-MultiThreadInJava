import java.util.Random;
import java.io.FileWriter;

public class ThreadSum {

    static final int SIZE = 1_000_000;
    static double[] a = new double[SIZE];
    static double[] b = new double[SIZE];
    static double[] sum = new double[SIZE];

    public static void main(String[] args) throws Exception {

        Random r = new Random();
        for (int i = 0; i < SIZE; i++) {
            a[i] = r.nextDouble() * 100;
            b[i] = r.nextDouble() * 100;
        }

        FileWriter writer = new FileWriter("result.csv");
        writer.write("Method,Time(ms)\n");

        long Single = System.currentTimeMillis();
        for (int i = 0; i < SIZE; i++) {
            sum[i] = a[i] + b[i];
        }
        long timeSingleThread= System.currentTimeMillis() - Single;
        System.out.println("Single thread: " + timeSingleThread + " ms");
        writer.write("Single Thread," + timeSingleThread + "\n");

      
        Thread t1 = new Thread(() -> {
            for (int i = 0; i < SIZE / 2; i++) {
                sum[i] = a[i] + b[i];
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = SIZE / 2; i < SIZE; i++) {
                sum[i] = a[i] + b[i];
            }
        });

        long startMulti = System.currentTimeMillis();
        t1.start();
        t2.start();

        t1.join();
        t2.join();

        long time = System.currentTimeMillis() - startMulti;
        System.out.println("Two threads: " + time + " ms");
        writer.write("Two Threads," + time+ "\n");

        writer.close();
        System.out.println("Execution time saved");
    }
}
