import java.util.List;

public class InsertionSortStrategy implements SortStrategy {
    @Override
    public String getName() {
        return "Insertion Sort (Iteratif)";
    }

    @Override
    public SortMetrics sort(List<Reservation> list) {
        long comparisons = 0;
        long startTime = System.nanoTime();

        int n = list.size();
        for (int i = 1; i < n; i++) {
            Reservation key = list.get(i);
            int j = i - 1;

            while (j >= 0) {
                comparisons++; 
                if (list.get(j).getLeadTime() > key.getLeadTime()) {
                    list.set(j + 1, list.get(j));
                    j--;
                } else {
                    break;
                }
            }
            list.set(j + 1, key);
        }

        long endTime = System.nanoTime();
        return new SortMetrics(getName(), endTime - startTime, comparisons);
    }
}