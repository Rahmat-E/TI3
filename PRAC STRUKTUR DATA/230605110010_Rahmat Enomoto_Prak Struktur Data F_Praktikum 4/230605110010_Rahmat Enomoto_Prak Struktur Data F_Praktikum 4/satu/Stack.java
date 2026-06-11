package satu;
class Stack {
    private Node top;

    public Stack() {
        this.top = null;
    }

    public void push(int id, String nama_barang) {
        Node newNode = new Node(id, nama_barang);
        if (top == null) {
            top = newNode;
        } else {
            newNode.next = top;
            top = newNode;
        }
    }

    public void pop() {
        if (top != null) {
            top = top.next;
        }
    }

    public void display() {
        if (top != null) {
            Node temp = top;
            System.out.println("Stack (top --> bottom):");
            while (temp != null) {
                System.out.println("{" + temp.id + ", " + temp.nama_barang + "}");
                temp = temp.next;
            }
        }
    }
}

