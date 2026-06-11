public class Node {
    public int Data;
    public Node next;
    public Node previous;

    public Node(int Data){
        this.Data=Data;
        this.next=null;
        this.previous=null;
    }

    public void displayNode(){
        System.out.println(Data+" ");
    }
}
