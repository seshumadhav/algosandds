package com.smc.algosandds.graphs.toplogicalsort;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/**
 * @author seshu
 */
public class DFSBased {

    private Map<Integer, List<Integer>> revAdjList = new HashMap<>();
    private int[] visited;
    private int numVertices;

    public DFSBased(int numVertices) {
        this.numVertices = numVertices;

        for (int i = 0; i < numVertices; i++) {
            revAdjList.put(i, new LinkedList<>());
        }

        visited = new int[] {0, 0, 0, 0, 0, 0};
    }


    public static final void main(String[] args) {
        DFSBased tsg = new DFSBased(6);

        tsg.addEdge(2, 3);
        tsg.addEdge(5, 2);
        tsg.addEdge(4, 0);
        tsg.addEdge(4, 1);
        tsg.addEdge(3, 1);
        tsg.addEdge(5, 0);

        tsg.printTSOrdering();
    }

    private void printTSOrdering() {
         printAdjList();

        for (int u = 0; u <  numVertices; u++) {
            if (visited[u] == 1) { // Already visisted. No need to process
                continue;
            }

            tsOrderingFor(u);
        }
        
    }

    private void tsOrderingFor(int u) {
        if (visited[u] == 1) {
            return;
        }

        for (int v : revAdjList.get(u)) {
            if (visited[v] == 1) {
                continue; // Already visited
            }

            tsOrderingFor(v); // Unvisited
        }

        visited[u] = 1;
        System.out.print(u + ", ");
    }

    private void printAdjList() {
        System.out.println("Rev Adjanceny List: ");
        for (Map.Entry<Integer, List<Integer>> e : revAdjList.entrySet()) {
            System.out.print(e.getKey() + " -> {");
            for (Integer v: e.getValue()) {
                System.out.print(v + ", ");
            }
            System.out.println("}");
        }
        System.out.println("");
    }

    private void addEdge(int u, int v) {
        revAdjList.get(v).add(u);
    }
}
