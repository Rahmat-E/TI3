public class Node {
    // jadi setiap elemen di linked list itu dalam bentuk node
    // node={Data,Node}
    public int Data; 
    public Node next;//menunjuk ke node selanjutnya 

    public Node(int Data){
        this.Data=Data;
    }
    
    public void displayLink(){
        System.out.print(Data+" ");
    }
}
