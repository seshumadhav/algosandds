package com.smc.algosandds.graphs.toplogicalsort;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/**
 * @author seshu
 */
public class KahnsAlgo {

    private final Map<Integer, List<Integer>> revAdjList = new HashMap<>();

    private final int[] visited;
    private int visitedVertexCount = 0;
    private final int numVertices;

    private final Map<Integer, Integer> indegree = new HashMap<>();

    public KahnsAlgo(int numVertices) {
        this.numVertices = numVertices;

        for (int i = 0; i < numVertices; i++) {
            this.revAdjList.put(i, new LinkedList<>());
            this.indegree.put(i, 0);
        }

        this.visited = new int[]{0, 0, 0, 0, 0, 0};
    }


    public static final void main(String[] args) {
        KahnsAlgo ka = new KahnsAlgo(6);

        ka.addEdge(2, 3);
        ka.addEdge(5, 2);
        ka.addEdge(4, 0);
        ka.addEdge(4, 1);
        ka.addEdge(3, 1);
        ka.addEdge(5, 0);

        ka.printTSOrdering();
    }

    private void printTSOrdering() {
        printAdjList();
        printIndegree();
        deduceOrdering();
    }

    private void deduceOrdering() {
        System.out.println("\nOrdering: ");
        while (this.visitedVertexCount != this.numVertices) {
            for (int u = 0; u < this.numVertices; u++) {
                if (this.visited[u] == 0 && this.indegree.get(u) == 0) {
                    System.out.print(u + ", ");
                    this.indegree.remove(u);
                    this.visited[u] = 1;
                    this.visitedVertexCount++;
                    decrementIndegreeForAllDependentsOf(u);
                }
            }
        }
    }

    private void decrementIndegreeForAllDependentsOf(int u) {
        for (int i = 0; i < this.numVertices; i++) {
            if (i != u) {
                if (this.revAdjList.get(i).contains(u)) {
                    this.indegree.put(i, this.indegree.get(i) - 1);
                }
            }
        }
    }

    private void printIndegree() {
        System.out.println("\nIndegree: ");
        for (Map.Entry<Integer, Integer> entry : this.indegree.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }

    private void printAdjList() {
        System.out.println("\nRev Adjanceny List: ");
        for (Map.Entry<Integer, List<Integer>> e : this.revAdjList.entrySet()) {
            System.out.print(e.getKey() + " -> {");
            for (Integer v : e.getValue()) {
                System.out.print(v + ", ");
            }
            System.out.println("}");
        }
        System.out.println("");
    }

    private void addEdge(int u, int v) {
        this.revAdjList.get(v).add(u);
        this.indegree.put(v, this.indegree.get(v) + 1);
    }
}
