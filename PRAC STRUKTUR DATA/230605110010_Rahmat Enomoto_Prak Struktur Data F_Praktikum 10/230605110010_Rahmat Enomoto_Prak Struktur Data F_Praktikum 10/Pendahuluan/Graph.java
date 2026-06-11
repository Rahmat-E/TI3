import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;
public class Graph {
    private final int MAX_VERTS = 20;
    private Vertex[] vertexList;  
    private int[][] adjMat;       
    private int nVerts;           
    private Stack<Integer> theStack; 
    private Queue<Integer> theQueue; 
    public Graph() {
        vertexList = new Vertex[MAX_VERTS];
        adjMat = new int[MAX_VERTS][MAX_VERTS];
        nVerts = 0;
        theStack = new Stack<>();
        theQueue = new LinkedList<>(); 
        
        for (int i = 0; i < MAX_VERTS; i++) {
            for (int j = 0; j < MAX_VERTS; j++) {
                adjMat[i][j] = 0;
            }
        }
    }
    public void addVertex(char label) {
        vertexList[nVerts++] = new Vertex(label);
    }
    public void addEdge(int start, int end) {
        adjMat[start][end] = 1;
        adjMat[end][start] = 1;  
    }
    public void display() {
        System.out.println("Adjacency:");
        for (int row = 0; row < nVerts; row++) {
            for (int col = 0; col < row; col++) {
                if (adjMat[row][col] == 1) {
                    System.out.println(vertexList[row].label + " -- " + vertexList[col].label);
                }
            }
        }
        System.out.println("");
    }

    // Depth First Search (DFS)
    public void dfs() {
        System.out.println("Visited using DFS algorithm:");
        vertexList[0].wasVisited = true;
        displayVertex(0);
        theStack.push(0);

        while (!theStack.isEmpty()) {
            int v = getAdjUnvisitedVertex(theStack.peek());
            if (v == -1) {
                theStack.pop();
            } else {
                vertexList[v].wasVisited = true;
                displayVertex(v);
                theStack.push(v);
            }
        }
        System.out.println("");
        resetFlags();
    }

    public void displayVertex(int v) {
        System.out.print(vertexList[v].label + " ");
    }

    public int getAdjUnvisitedVertex(int v) {
        for (int i = 0; i < nVerts; i++) {
            if (adjMat[v][i] == 1 && !vertexList[i].wasVisited) {
                return i;
            }
        }
        return -1;
    }

    private void resetFlags() {
        for (int i = 0; i < nVerts; i++) {
            vertexList[i].wasVisited = false;
        }
    }
    // BFS
    public void bfs() {
        System.out.println("Visited using BFS algorithm:");
        vertexList[0].wasVisited = true;
        displayVertex(0);
        theQueue.offer(0);  
        int v2;

        while (!theQueue.isEmpty()) {
            int v1 = theQueue.poll(); 
            while ((v2 = getAdjUnvisitedVertex(v1)) != -1) {
                vertexList[v2].wasVisited = true;
                displayVertex(v2);
                theQueue.offer(v2);  
            }
        }
        System.out.println("");
        resetFlags();
    }

    // Minimum Spanning Tree (MST) 
    public void mst() {
        System.out.println("Minimum Spanning Tree (MST):");
        vertexList[0].wasVisited = true;
        theStack.push(0);

        while (!theStack.isEmpty()) {
            int currentVertex = theStack.peek();
            int v = getAdjUnvisitedVertex(currentVertex);
            if (v == -1) {
                theStack.pop();
            } else {
                vertexList[v].wasVisited = true;
                theStack.push(v);
                displayVertex(currentVertex);
                System.out.print(" -- ");
                displayVertex(v);
                System.out.println("");
            }
        }
        resetFlags();
    }
}
