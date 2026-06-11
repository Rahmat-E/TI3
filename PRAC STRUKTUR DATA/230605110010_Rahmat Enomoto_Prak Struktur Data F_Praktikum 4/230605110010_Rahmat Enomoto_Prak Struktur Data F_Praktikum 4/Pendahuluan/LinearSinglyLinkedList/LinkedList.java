public class LinkedList {
    private LinkSingle first;
    public LinkedList(){
        first=null;
    }

    public boolean isEmpty(){
        return(first==null);
    }

    public void insertFirst(int Data) {
        LinkSingle newLink = new LinkSingle(Data);
        newLink.next = first;
        first = newLink;
    }
    public LinkSingle deleteFirst() {
        LinkSingle temp = first;
        first = first.next;
        return temp;
    }
    
    public LinkSingle find(int key) {
        LinkSingle current = first;
        while (current.Data != key) {
            if (current.next == null) {
                return null;
            } else {
                current = current.next;
            }
        }
        return current;
        }
    
        public LinkSingle delete(int key){
            LinkSingle current = first;
            LinkSingle previous = first;
            while (current.Data != key) {
                if (current.next == null) {
                    return null;
                } else {
                    previous = current;
                    current = current.next;
                }
            }
            if (current==first){
                first=first.next;
            }else{
                previous.next=current.next;
            }
            return current;
        }

        public void displayList() {
            System.out.println("List(first-->last):");
            LinkSingle current = first;
            while (current != null) {
            current.displayLink();
            current = current.next;
            }
            System.out.println("");
        }
        public void insertLast(int Data) {
            LinkSingle newLink = new LinkSingle(Data);
                LinkSingle current = first;
                while (current.next != null) { 
                    current = current.next;
                }
                current.next = newLink; 
                newLink.next=null;
        } 

        public void deleteLast(){
            LinkSingle current=first;
            while(current.next.next !=null){
                current=current.next;
            }
            current.next=null;
        }
           
}
