package dua_praktikum;
class Queue {
    private Nodes front, rear;
    public Queue() {
        this.front = null;
        this.rear = null;
    }
    public void insert(int nim, String nama) {
        Nodes newNode = new Nodes(nim, nama);
        if (rear == null) {
            front = rear = newNode;  
        } else {
            rear.next = newNode;  
            rear = newNode; 
        }
    }
    public void remove() {
        if (front == null) {
            System.out.println("Antrian kosong, tidak ada yang bisa dihapus.");
        } else {
            front = front.next; 
            if (front == null) {
                rear = null; 
            }
        }
    }
    public void display() {
        if (front == null) {
            System.out.println("Antrian kosong.");
        } else {
            Nodes temp = front;
            System.out.println("Queue (front --> rear):");
            while (temp != null) {
                System.out.println(temp.nim + " " + temp.nama);
                temp = temp.next;
            }
        }
        System.out.println();  
    }
}

