import java.util.LinkedList;
import java.util.ListIterator;

public class SortedListPQ<K extends Comparable<K>, V>
        implements PriorityQueue<K, V> {

    private LinkedList<MyEntry<K, V>> list = new LinkedList<>();

    public boolean isEmpty() {
        return list.isEmpty();
    }

    // Insert the entry in the correct position O(n)
    public void insert(K key, V value) {
        MyEntry<K, V> newEntry = new MyEntry<>(key, value);

        ListIterator<MyEntry<K, V>> iterator = list.listIterator();

        while (iterator.hasNext()) {
            if (iterator.next().compareTo(newEntry) > 0) {
                iterator.previous();
                iterator.add(newEntry);
                return;
            }
        }

        // Add to the end if it has the largest key
        list.addLast(newEntry);
    }

    // View the smallest entry O(1)
    public MyEntry<K, V> min() {
        return isEmpty() ? null : list.getFirst();
    }

    // Remove the smallest entry O(1)
    public MyEntry<K, V> removeMin() {
        return isEmpty() ? null : list.removeFirst();
    }
}