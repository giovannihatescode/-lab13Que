public interface PriorityQueue<K extends Comparable<K>, V> {

    // Add a new entry
    void insert(K key, V value);

    // Remove the entry with the smallest key
    MyEntry<K, V> removeMin();

    // View the smallest entry without removing it
    MyEntry<K, V> min();

    // Check if the queue is empty
    boolean isEmpty();
}