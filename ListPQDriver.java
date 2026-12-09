import java.util.ListIterator;
public void insert(K key, V value) {
    MyEntry<K, V> newEntry = new MyEntry<>(key, value);

    ListIterator<MyEntry<K, V>> iterator = list.listIterator();

    // Find the correct position for the new entry
    while (iterator.hasNext()) {
        if (iterator.next().compareTo(newEntry) > 0) {
            iterator.previous();
            iterator.add(newEntry);
            return;
        }
    }

    // Add at the end if the key is the largest
    list.addLast(newEntry);
}