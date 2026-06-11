package praktikum;

public class HashTableApp {
    public static void main(String[] args) {
        HashTable hashTable = new HashTable(19); 

        hashTable.insert(656);
        hashTable.insert(715);
        hashTable.insert(658);
        hashTable.insert(777);
        hashTable.insert(837);
        hashTable.insert(420);
        hashTable.insert(599);
        hashTable.insert(489);
        hashTable.insert(12);
        hashTable.insert(898);

        hashTable.displayTable();

        int searchKey = 420;
        System.out.println("\nMencari elemen " + searchKey + " di dalam hash table:");
        Data foundItem = hashTable.find(searchKey);
        if (foundItem != null) {
            System.out.println("Item " + searchKey + " ditemukan.");
        } else {
            System.out.println("Item " + searchKey + " tidak ditemukan.");
        }

        int notFoundKey = 481;
        System.out.println("\nMencari elemen " + notFoundKey + " di dalam hash table:");
        Data notFoundItem = hashTable.find(notFoundKey);
        if (notFoundItem != null) {
            System.out.println("Item " + notFoundKey + " ditemukan.");
        } else {
            System.out.println("Item " + notFoundKey + " tidak ditemukan.");
        }
    }
}

