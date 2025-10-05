package cli;

import algorithms.Kadane;
import algorithms.KadaneResult;
import metrics.PerformanceTracker;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.Random;

public class BenchmarkRunner {

    enum Dist { RANDOM, ALL_NEGATIVE, MIXED }

    public static void main(String[] args) {
        int[] sizes = args.length > 0
                ? Arrays.stream(args[0].split(",")).mapToInt(Integer::parseInt).toArray()
                : new int[]{100, 1000, 10000, 100000};
        int trials = args.length > 1 ? Integer.parseInt(args[1]) : 3;

        String csv = "docs/performance-plots/kadane_results.csv";
        ensureParent(csv);
        writeCSVHeader(csv);

        for (int n : sizes) {
            for (Dist d : Dist.values()) {
                for (int t = 1; t <= trials; t++) {
                    int[] arr = generate(n, d, 42L + t);
                    PerformanceTracker pt = new PerformanceTracker();
                    Kadane kadane = new Kadane(pt);

                    pt.start();
                    KadaneResult res = kadane.maxSubArray(arr);
                    pt.stop();

                    appendCSV(csv, n, d.name(), t, pt, res);
                    System.out.printf("n=%d dist=%s trial=%d time=%dns maxSum=%d [%d,%d]%n",
                            n, d, t, pt.timeNs(), res.maxSum, res.start, res.end);
                }
            }
        }
        System.out.println("CSV saved to: " + new File(csv).getAbsolutePath());
    }

    static void ensureParent(String path) {
        File f = new File(path).getParentFile();
        if (f != null && !f.exists()) f.mkdirs();
    }

    static int[] generate(int n, Dist dist, long seed) {
        Random r = new Random(seed);
        int[] a = new int[n];
        switch (dist) {
            case RANDOM -> {
                for (int i = 0; i < n; i++) a[i] = r.nextInt(2001) - 1000;
            }
            case ALL_NEGATIVE -> {
                for (int i = 0; i < n; i++) a[i] = -r.nextInt(1000) - 1;
            }
            case MIXED -> {
                int block = Math.max(5, n / 20);
                for (int i = 0; i < n; i++) {
                    boolean pos = ((i / block) % 2 == 0);
                    a[i] = pos ? r.nextInt(50) : -r.nextInt(50);
                }
            }
        }
        return a;
    }

    static void writeCSVHeader(String file) {
        try (FileWriter fw = new FileWriter(file, false)) {
            fw.write("n,distribution,trial,timeNs,reads,writes,comparisons,updates,swaps,bytesAllocated,maxSum,start,end\n");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static void appendCSV(String file, int n, String dist, int trial,
                          PerformanceTracker pt, KadaneResult res) {
        try (FileWriter fw = new FileWriter(file, true)) {
            fw.write(n + "," + dist + "," + trial + "," + pt.timeNs() + "," +
                    pt.reads() + "," + pt.writes() + "," + pt.comparisons() + "," +
                    pt.updates() + "," + pt.swaps() + "," + pt.bytesAllocated() + "," +
                    res.maxSum + "," + res.start + "," + res.end + "\n");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
