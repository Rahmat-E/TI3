
public class LinkedListMethod {
    Node head;  
    Node tail;  

    public LinkedListMethod() {
        this.head = null;
        this.tail = null;
    }

    // tambah transaksi baru(insertLast)
    public void add(Transaction transaction) {
        Node newNode = new Node(transaction);

        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
    }

    // cek kosong atau tidak
    public boolean isEmpty() {
        return head == null;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Tidak ada transaksi untuk ditampilkan.");
            return;
        }

        Node current = head;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}
