import java.util.ArrayList;
import java.util.List;

public class MergeSortStrategy implements SortStrategy {
    private long comparisons;

    @Override
    public String getName() {
        return "Merge Sort (Rekursif)";
    }

    @Override
    public SortMetrics sort(List<Reservation> list) {
        comparisons = 0;
        long startTime = System.nanoTime();

        if (list.size() > 1) {
            mergeSort(list, 0, list.size() - 1);
        }

        long endTime = System.nanoTime();
        return new SortMetrics(getName(), endTime - startTime, comparisons);
    }

    private void mergeSort(List<Reservation> list, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSort(list, left, mid);
            mergeSort(list, mid + 1, right);
            merge(list, left, mid, right);
        }
    }

    private void merge(List<Reservation> list, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        List<Reservation> leftList = new ArrayList<>(n1);
        List<Reservation> rightList = new ArrayList<>(n2);

        for (int i = 0; i < n1; i++) leftList.add(list.get(left + i));
        for (int j = 0; j < n2; j++) rightList.add(list.get(mid + 1 + j));

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            comparisons++;
            if (leftList.get(i).getLeadTime() <= rightList.get(j).getLeadTime()) {
                list.set(k++, leftList.get(i++));
            } else {
                list.set(k++, rightList.get(j++));
            }
        }

        while (i < n1) list.set(k++, leftList.get(i++));
        while (j < n2) list.set(k++, rightList.get(j++));
    }
}
