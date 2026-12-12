import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class CsvDataLoader {
    
    public static List<Reservation> loadFromCsv(String filePath, int limit) {
        List<Reservation> data = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line = br.readLine();
            if (line == null) return data;

            String[] headers = line.split(",");
            int idxLeadTime = -1, idxYear = -1, idxMonth = -1;

            for (int i = 0; i < headers.length; i++) {
                String col = headers[i].trim().replace("\"", "");
                if (col.equals("lead_time")) idxLeadTime = i;
                else if (col.equals("arrival_date_year")) idxYear = i;
                else if (col.equals("arrival_date_month")) idxMonth = i;
            }

            int idCounter = 1;
            while ((line = br.readLine()) != null && data.size() < limit) {
                String[] cols = line.split(",");
                if (cols.length > Math.max(idxLeadTime, Math.max(idxYear, idxMonth))) {
                    int leadTime = Integer.parseInt(cols[idxLeadTime].trim());
                    int year = Integer.parseInt(cols[idxYear].trim());
                    String month = cols[idxMonth].trim().replace("\"", "");
                    data.add(new Reservation(idCounter++, leadTime, year, month));
                }
            }
        } catch (IOException e) {
            System.err.println("Gagal membaca CSV, menggunakan data sintetis fallback: " + e.getMessage());
            Random rand = new Random(42);
            String[] months = {"July", "August", "September", "October"};
            for (int i = 1; i <= limit; i++) {
                data.add(new Reservation(i, rand.nextInt(365), 2016, months[i % 4]));
            }
        }
        int baseSize = data.size();
        int nextId = baseSize + 1;
        while (data.size() < limit && baseSize > 0) {
            Reservation template = data.get((data.size()) % baseSize);
            data.add(new Reservation(nextId++, template.getLeadTime(), template.getArrivalYear(), template.getArrivalMonth()));
        }
        return data;
    }
    public static List<Reservation> prepareAverageCase(List<Reservation> baseData) {
        List<Reservation> copy = new ArrayList<>(baseData);
        Collections.shuffle(copy, new Random(13)); // Seed tetap agar reprodusibel
        return copy;
    }
    public static List<Reservation> prepareNearlySortedCase(List<Reservation> baseData) {
        List<Reservation> copy = new ArrayList<>(baseData);
        new MergeSortStrategy().sort(copy);
        int unsortedCount = Math.max(1, (int) (copy.size() * 0.05));
        Random rand = new Random(13);
        for (int i = copy.size() - unsortedCount; i < copy.size(); i++) {
            int swapIdx = copy.size() - 1 - rand.nextInt(unsortedCount);
            Reservation temp = copy.get(i);
            copy.set(i, copy.get(swapIdx));
            copy.set(swapIdx, temp);
        }
        return copy;
    }
    public static List<Reservation> prepareWorstCase(List<Reservation> baseData) {
        List<Reservation> copy = new ArrayList<>(baseData);
        new MergeSortStrategy().sort(copy);
        Collections.reverse(copy);
        return copy;
    }
}