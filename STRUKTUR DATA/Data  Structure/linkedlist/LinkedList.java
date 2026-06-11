public class LinkedList {
    private Node first;

    // constructor: dijalankan pertamakali saat program di  run
    public LinkedList(){
        first = null;
    }

    // memeriksa linked list kosong atau tidak
    public boolean isEmpty(){
        return(first==null);
    }

    //insert  item di awal linked list
    public void insertFirst(int Data){
        Node newNode = new Node(Data);
        newNode.next=first;
        first=newNode;
    }

    //delete first node
    public Node deleteFirst(){
        Node temp=first;
        first=first.next;
        return temp;
    }

    //mencari node
    public Node find(int key){
        Node current=first;
        while(current.Data != key){
            if(current.next==null){
                return null;
            }else{
                current=current.next;
            }
        }
        return current;
    }
    
    // menghapus Node berdasarkan key
    // First -> 10 - 30 - 43 - 59 - NUll
    // key = 59
    public Node delete(int key){
        Node current=first;
        Node previous=first;
        while (current.Data !=key) {
            if(current.next==null){
                return null;
            }else{
                previous=current;
                current=current.next;
            }
        }// menghapus node(key)
        if(current==first){
            first=first.next;
        }else{
            previous.next=current.next;
        }
        return current;
    }

    public void displayList(){
        System.out.println("List(first -->Last)");
        Node current=first;
        while (current!=null){
            current.displayLink();
            current=current.next;
        }System.out.println();
    }
}
