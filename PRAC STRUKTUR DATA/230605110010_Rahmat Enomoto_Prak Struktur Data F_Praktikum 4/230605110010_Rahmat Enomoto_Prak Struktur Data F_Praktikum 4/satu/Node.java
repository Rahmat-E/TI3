package satu;
class Node {
    int id;
    String nama_barang;
    Node next;
    
    public Node(int id, String nama_barang) {
        this.id = id;
        this.nama_barang = nama_barang;
        this.next = null;
    }
}

