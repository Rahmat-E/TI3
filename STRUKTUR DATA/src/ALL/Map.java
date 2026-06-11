package ALL;

public class Map<K, V> {
    private LinkedList<Entry<K, V>>[] table;
    private int capacity = 16; // Ukuran default
    private int size = 0;

    public Map() {
        table = new LinkedList[capacity];
        for (int i = 0; i < capacity; i++) {
            table[i] = new LinkedList<>();
        }
    }

    // Menambahkan pasangan key-value
    public void put(K key, V value) {
        int index = getIndex(key);
        LinkedList<Entry<K, V>> bucket = table[index];
        for (int i = 0; i < bucket.size(); i++) {
            Entry<K, V> entry = bucket.get(i);
            if (entry.key.equals(key)) {
                entry.value = value;
                return;
            }
        }
        bucket.add(new Entry<>(key, value));
        size++;
    }

    // Mengambil nilai berdasarkan key
    public V get(K key) {
        int index = getIndex(key);
        LinkedList<Entry<K, V>> bucket = table[index];
        for (int i = 0; i < bucket.size(); i++) {
            Entry<K, V> entry = bucket.get(i);
            if (entry.key.equals(key)) {
                return entry.value;
            }
        }
        return null;
    }

    // Mengambil semua key sebagai LinkedList yang bisa diiterasi
    public LinkedList<K> keySet() {
        LinkedList<K> keys = new LinkedList<>();
        for (int i = 0; i < capacity; i++) {
            LinkedList<Entry<K, V>> bucket = table[i];
            for (int j = 0; j < bucket.size(); j++) {
                keys.add(bucket.get(j).key);
            }
        }
        return keys;
    }

    // Menentukan indeks untuk key
    private int getIndex(K key) {
        return Math.abs(key.hashCode()) % capacity;
    }

    // Menampilkan jumlah elemen
    public int size() {
        return size;
    }

    private static class Entry<K, V> {
        K key;
        V value;

        public Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }
}
