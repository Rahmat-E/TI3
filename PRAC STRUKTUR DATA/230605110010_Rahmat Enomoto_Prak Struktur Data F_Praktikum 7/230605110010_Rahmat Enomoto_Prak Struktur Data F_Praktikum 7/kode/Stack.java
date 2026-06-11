import java.util.ArrayList;

public class Stack {
    private ArrayList<Node> stackArray;
    private int top;

    public Stack() {
        stackArray = new ArrayList<>();
        top = -1;
    }

    public void push(Node j) {
        stackArray.add(j);
        top++;
    }

    public Node pop() {
        if (isEmpty()) {
            return null;
        }
        Node temp = stackArray.get(top);
        stackArray.remove(top);
        top--;
        return temp;
    }

    public boolean isEmpty() {
        return (top == -1);
    }
}
