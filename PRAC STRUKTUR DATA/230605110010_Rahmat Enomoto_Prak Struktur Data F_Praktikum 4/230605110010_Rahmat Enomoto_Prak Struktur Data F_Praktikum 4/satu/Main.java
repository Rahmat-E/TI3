package satu;

public class Main {
    public static void main(String[] args) {
        Stack stack = new Stack();

        stack.push(1, "VCD");
        stack.push(2, "TV");

        stack.display();

        stack.push(3, "Kulkas");
        stack.push(4, "PC");
        stack.push(5, "Rice Cooker");
        stack.push(6, "Dispenser");

   
        stack.display();

     
        stack.pop();
        stack.pop();

        stack.display();
    }
}


