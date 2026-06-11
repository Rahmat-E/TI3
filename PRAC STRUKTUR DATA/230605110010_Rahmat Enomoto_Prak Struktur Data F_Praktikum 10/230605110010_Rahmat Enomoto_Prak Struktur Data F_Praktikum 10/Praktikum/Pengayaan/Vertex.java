package Praktikum.Pengayaan;
import java.util.LinkedList;
public class Vertex {
    public char label;
    public LinkedList<Node> neighbors;
    public boolean wasVisited;

    public Vertex(char label) {
        this.label = label;
        this.neighbors = new LinkedList<>();
        this.wasVisited = false;
    }

    public void addNeighbor(Node node) {
        neighbors.add(node);
    }
}

