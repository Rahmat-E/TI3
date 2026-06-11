package praktikum;
public class HashTable {
    private Data[] hashArray;
    private int size;
    public HashTable(int size) {
        this.size = size;
        hashArray = new Data[size];
    }
    public int hashFunc(int key) {
        return key % size;
    }
    public void insert(int key) {
        Data item = new Data(key);
        int hashVal = hashFunc(key);
        int i = 1;
        while (hashArray[hashVal] != null) {
            hashVal = (hashFunc(key) + i * i) % size; 
            i++;
        }
        hashArray[hashVal] = item;
    }
    public Data find(int key) {
        int hashVal = hashFunc(key);
        int i = 1;
        while (hashArray[hashVal] != null) {
            if (hashArray[hashVal].getKey() == key) {
                return hashArray[hashVal];
            }
            hashVal = (hashFunc(key) + i * i) % size;
            i++;
        }
        return null;
    }
    public void displayTable() {
        System.out.println("---------------------------------");
        System.out.println("| Index | Key                   |");
        System.out.println("---------------------------------");
        for (int i = 0; i < size; i++) {
            if (hashArray[i] != null) {
                System.out.printf("| %5d | %-20d |\n", i, hashArray[i].getKey());
            } else {
                System.out.printf("| %5d | %-20s |\n", i, "");
            }
        }
        System.out.println("---------------------------------");
    }
    
}

