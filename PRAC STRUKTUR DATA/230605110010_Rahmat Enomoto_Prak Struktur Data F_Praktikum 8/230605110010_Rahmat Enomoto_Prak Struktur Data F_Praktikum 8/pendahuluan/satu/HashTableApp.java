public class HashTableApp {
    public static void main(String[] args) {
        HashTable hashTable = new HashTable(15);

        hashTable.insert(10);
        hashTable.insert(22);
        hashTable.insert(31);
        hashTable.insert(4);
        hashTable.insert(15);
        hashTable.insert(28);
        hashTable.insert(17);
        hashTable.insert(88);
        hashTable.insert(59);
        hashTable.insert(25);

        System.out.println("10: ");
        hashTable.displayTable();

        hashTable.insert(90);
        hashTable.insert(91);
        hashTable.insert(92);
        hashTable.insert(93);
        hashTable.insert(95);

        System.out.println("15: ");
        hashTable.displayTable();




        System.out.println("method find: "+hashTable.find(22));
        System.out.println("method del: "+hashTable.delete(15));
        hashTable.displayTable();


    }
}
