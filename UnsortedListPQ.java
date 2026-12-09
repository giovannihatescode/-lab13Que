import java.util.LinkedList;

public class UnsortedListPQ<K extends Comparable<K>, V>
        implements PriorityQueue<K, V> {

    private LinkedList<MyEntry<K, V>> list = new LinkedList<>();

    public boolean isEmpty() {
        return list.isEmpty();
    }

    // Add an entry to the end of the list O(1)
    public void insert(K key, V value) {
        list.addLast(new MyEntry<>(key, value));
    }

    // Search the list for the smallest key
    public MyEntry<K, V> min() {
        if (isEmpty()) return null;

        MyEntry<K, V> minEntry = list.getFirst();

        for (MyEntry<K, V> entry : list) {
            if (entry.compareTo(minEntry) < 0) {
                minEntry = entry;
            }
        }

        return minEntry;
    }

    // Find and remove the smallest entry O(n)
    public MyEntry<K, V> removeMin() {
        if (isEmpty()) return null;

        MyEntry<K, V> minEntry = min();
        list.remove(minEntry);

        return minEntry;
    }
}