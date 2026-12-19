import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MainApp {
    private static final String CSV_PATH = "data/hotel_bookings.csv";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        FrontOfficeSorter sorter = new FrontOfficeSorter(new InsertionSortStrategy());

        while (true) {
            System.out.println("\n=== SISTEM MANAJEMEN RESERVASI FRONT OFFICE ===");
            System.out.println("1. Simulasi Pengurutan Reservasi (Mode Interaktif)");
            System.out.println("2. Jalankan Benchmark Lengkap (n = 100 s.d. 1000, 3 Skenario)");
            System.out.println("3. Keluar");
            System.out.print("Pilih menu: ");
            int menu = scanner.nextInt();

            if (menu == 1) {
                System.out.print("Masukkan jumlah data reservasi (misal 20): ");
                int n = scanner.nextInt();
                List<Reservation> data = CsvDataLoader.loadFromCsv(CSV_PATH, n);

                System.out.println("Pilih Algoritma:");
                System.out.println("1. Insertion Sort (Iteratif)");
                System.out.println("2. Merge Sort (Rekursif)");
                System.out.print("Pilihan: ");
                int algo = scanner.nextInt();

                if (algo == 1) sorter.setStrategy(new InsertionSortStrategy());
                else sorter.setStrategy(new MergeSortStrategy());

                SortMetrics metrics = sorter.executeSort(data);

                System.out.println("\n--- Hasil Pengurutan (Top 10 Prioritas Kedatangan) ---");
                for (int i = 0; i < Math.min(10, data.size()); i++) {
                    System.out.println(data.get(i));
                }
                System.out.println("------------------------------------------------------");
                System.out.printf("Algoritma         : %s\n", metrics.getAlgorithmName());
                System.out.printf("Waktu Eksekusi    : %.4f ms (%d ns)\n", 
                                  metrics.getExecutionTimeMillis(), metrics.getExecutionTimeNano());
                System.out.printf("Jumlah Perbandingan: %d kali\n", metrics.getComparisons());

            } else if (menu == 2) {
                runFullBenchmark();
            } else {
                break;
            }
        }
        scanner.close();
    }

    private static void runFullBenchmark() {
        int[] sizes = {100, 200, 400, 600, 800, 1000};
        SortStrategy insertion = new InsertionSortStrategy();
        SortStrategy merge = new MergeSortStrategy();
        FrontOfficeSorter sorter = new FrontOfficeSorter(insertion);

        List<Reservation> warmupData = CsvDataLoader.loadFromCsv(CSV_PATH, 200);
        for (int i = 0; i < 50; i++) {
            sorter.setStrategy(insertion);
            sorter.executeSort(new ArrayList<>(warmupData));
            sorter.setStrategy(merge);
            sorter.executeSort(new ArrayList<>(warmupData));
        }

        System.out.println("\n=== HASIL BENCHMARK ===");
        System.out.printf("%-22s | %6s | %16s | %16s | %14s | %16s%n",
                "Skenario", "N", "Insertion (ms)", "Perbandingan", "Merge (ms)", "Perbandingan");
        System.out.println("----------------------+--------+------------------+------------------+----------------+------------------");

        String[] scenarios = {"Best_NearlySorted", "Average_Random", "Worst_Reversed"};

        for (String scenario : scenarios) {
            for (int n : sizes) {
                List<Reservation> raw = CsvDataLoader.loadFromCsv(CSV_PATH, n);
                List<Reservation> testData;

                if (scenario.equals("Best_NearlySorted")) {
                    testData = CsvDataLoader.prepareNearlySortedCase(raw);
                } else if (scenario.equals("Average_Random")) {
                    testData = CsvDataLoader.prepareAverageCase(raw);
                } else {
                    testData = CsvDataLoader.prepareWorstCase(raw);
                }

                long totalInsNano = 0, insComp = 0;
                long totalMergeNano = 0, mergeComp = 0;
                int runs = 10;

                for (int r = 0; r < runs; r++) {
                    List<Reservation> copyIns = new ArrayList<>(testData);
                    sorter.setStrategy(insertion);
                    SortMetrics mIns = sorter.executeSort(copyIns);
                    totalInsNano += mIns.getExecutionTimeNano();
                    insComp = mIns.getComparisons();

                    List<Reservation> copyMerge = new ArrayList<>(testData);
                    sorter.setStrategy(merge);
                    SortMetrics mMerge = sorter.executeSort(copyMerge);
                    totalMergeNano += mMerge.getExecutionTimeNano();
                    mergeComp = mMerge.getComparisons();
                }

                double avgInsMs = (totalInsNano / (double) runs) / 1_000_000.0;
                double avgMergeMs = (totalMergeNano / (double) runs) / 1_000_000.0;

                System.out.printf("%-22s | %6d | %16.5f | %16d | %14.5f | %16d%n",
                        scenario.replace('_', ' '), n, avgInsMs, insComp, avgMergeMs, mergeComp);
            }
        }
    }
}