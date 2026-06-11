package Praktikum.Pengayaan;

public class Graph {
    private final int MAX_VERTS = 20;
    private Vertex[] vertexList;  
    private int nVerts;          

    public Graph() {
        vertexList = new Vertex[MAX_VERTS];
        nVerts = 0;
    }

    public void addVertex(char label) {
        vertexList[nVerts++] = new Vertex(label);
    }

    public void addEdge(int start, int end) {
        Node newNode = new Node(end);
        vertexList[start].addNeighbor(newNode);
    }

    public void display() {
        System.out.println("Adjacency List (Directed):");
        for (int i = 0; i < nVerts; i++) {
            System.out.print(vertexList[i].label + " --> ");
            if (!vertexList[i].neighbors.isEmpty()) {
                Node current = vertexList[i].neighbors.getFirst();
                while (current != null) {
                    System.out.print(vertexList[current.vertexIndex].label + " ");
                    current = current.next;
                }
            } else {
                System.out.print("No neighbors");
            }
            System.out.println();
        }
    }
}
