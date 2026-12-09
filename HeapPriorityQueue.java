import java.util.ArrayList;

public class HeapPriorityQueue<K extends Comparable<K>> {

    private ArrayList<K> heap = new ArrayList<>();

    protected int parent(int j) {
        return (j - 1) / 2;
    }

    protected int left(int j) {
        return 2 * j + 1;
    }

    protected int right(int j) {
        return 2 * j + 2;
    }

    public int size() {
        return heap.size();
    }

    public boolean isEmpty() {
        return heap.isEmpty();
    }

    // Swap two elements in the heap
    private void swap(int i, int j) {
        K temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }

    // Insert a new element
    public void insert(K key) {
        heap.add(key);
        upheap(heap.size() - 1);
    }

    // Remove the smallest element
    public K removeMin() {
        if (isEmpty()) return null;

        K answer = heap.get(0);
        K last = heap.remove(heap.size() - 1);

        if (!heap.isEmpty()) {
            heap.set(0, last);
            downheap(0);
        }

        return answer;
    }

    public K min() {
        return isEmpty() ? null : heap.get(0);
    }

    // Move smaller elements toward the top
    private void upheap(int j) {
        while (j > 0) {
            int p = parent(j);

            if (heap.get(j).compareTo(heap.get(p)) >= 0) {
                break;
            }

            swap(j, p);
            j = p;
        }
    }

    // Move larger elements toward the bottom
    private void downheap(int j) {
        while (left(j) < heap.size()) {
            int smallChild = left(j);
            int rightChild = right(j);

            // Find the smaller child
            if (rightChild < heap.size() &&
                heap.get(rightChild).compareTo(
                    heap.get(smallChild)) < 0) {

                smallChild = rightChild;
            }

            // Stop when the heap is correctly ordered
            if (heap.get(smallChild).compareTo(heap.get(j)) >= 0) {
                break;
            }

            swap(j, smallChild);
            j = smallChild;
        }
    }
}