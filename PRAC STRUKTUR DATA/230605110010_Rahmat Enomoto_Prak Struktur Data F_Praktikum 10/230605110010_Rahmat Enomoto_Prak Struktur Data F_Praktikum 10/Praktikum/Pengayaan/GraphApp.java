package Praktikum.Pengayaan;

public class GraphApp {
    public static void main(String[] args) {
        Graph theGraph = new Graph();

        theGraph.addVertex('A');
        theGraph.addVertex('B');
        theGraph.addVertex('C');
        theGraph.addVertex('D');
        theGraph.addVertex('E');

        theGraph.addEdge(0, 2);  // A --> C
        theGraph.addEdge(1, 0);  // B --> A
        theGraph.addEdge(1, 4);  // B --> E
        theGraph.addEdge(3, 4);  // D --> E
        theGraph.addEdge(4, 2);  // E --> C

        theGraph.display();
    }
}

