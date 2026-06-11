package ALL;

import java.util.Iterator;
import java.util.LinkedList;

public class Queue<T> implements Iterable<T> {
    private LinkedList<T> list;  // Menyimpan elemen dalam LinkedList
    
    // Konstruktor untuk menginisialisasi antrian
    public Queue() {
        list = new LinkedList<>();
    }

    // Menambah elemen ke antrian
    public void enqueue(T item) {
        list.addLast(item);
    }

    // Mengambil dan menghapus elemen pertama dari antrian
    public T dequeue() {
        return list.removeFirst();
    }

    // Mengecek apakah antrian kosong
    public boolean isEmpty() {
        return list.isEmpty();
    }

    // Mengembalikan ukuran antrian
    public int size() {
        return list.size();
    }

    // Implementasi iterator untuk memungkinkan antrian diiterasi menggunakan for-each
    @Override
    public Iterator<T> iterator() {
        return list.iterator();  // Mengembalikan iterator untuk LinkedList
    }
}
