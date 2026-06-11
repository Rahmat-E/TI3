public class LinkedListApp {
public static void main(String[] args) {
    LinkedList Linked = new LinkedList();

    Linked.insertFirst(10);
    Linked.insertFirst(20);
    Linked.insertFirst(30);
    Linked.displayList();
    Linked.delete(30);
    Linked.displayList();
    }
}
