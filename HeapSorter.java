import java.util.Arrays;
import java.util.Random;

public class HeapSorter {

    public static void heapSort(Integer[] arr) {

        HeapPriorityQueue<Integer> pq =
                new HeapPriorityQueue<>();

        // Insert all elements into the heap
        for (Integer x : arr) {
            pq.insert(x);
        }

        // Remove elements in ascending order
        for (int i = 0; i < arr.length; i++) {
            arr[i] = pq.removeMin();
        }
    }

    public static void main(String[] args) {

        Integer[] data = new Integer[10];
        Random rand = new Random();

        // Generate 10 random numbers
        for (int i = 0; i < data.length; i++) {
            data[i] = rand.nextInt(100);
        }

        // Display the original array
        System.out.println("Before Sorting: " +
                Arrays.toString(data));

        heapSort(data);

        // Display the sorted array
        System.out.println("After Sorting:  " +
                Arrays.toString(data));
    }
}