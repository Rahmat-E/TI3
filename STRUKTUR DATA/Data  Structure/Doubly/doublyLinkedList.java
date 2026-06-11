public class doublyLinkedList {
    private Node first;
    private Node last;
    
    public doublyLinkedList(){
        first=null;
        last=null;
    }
    public boolean isEmpty(){
        return first==null;
    }

    public void insertFirst(int Data){
        Node newNode=new Node(Data);
        if (isEmpty()) {
            first = newNode;
            last = newNode;
        }else{
            first.previous = newNode;  // The current first's previous now points to the new node
            newNode.next = first;      // The new node's next points to the current first node
            first = newNode;    
        }
        
    }
}
