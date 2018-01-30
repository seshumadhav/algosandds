package com.smc.algosandds.graphs.mst;

import java.util.ArrayList;
import java.util.List;

/**
 * @author seshu
 */
public class Prims {

    public static final int MAX = Integer.MAX_VALUE;

    private int[][] adjMatrix;
    private List<Integer> visited;
    private int numVertices;
    private int[] parent;

    public static void main(String[] args) {
        Prims algo = new Prims();

        int[][] inputAdjMatrix = {
                {
                        MAX, 10, 30, 15
                },
                {
                        10, MAX, 40, MAX
                },
                {
                        30, 40, MAX, 50
                },
                {
                        15, MAX, 50, MAX
                }
        };

        algo.feedGraph(inputAdjMatrix);
        algo.run();
    }

    private void run() {
        this.visited.add(0);
        this.parent[0] = -1;

        while (this.visited.size() < this.numVertices) {

            int closestFrom = -1;
            int closestTo = -1;
            int closestDistance = MAX;

            // Find out which vertex in visited set, has a vertex closer than all other respected closest vertex from all vertices in visited set
            for (int vertex : this.visited) {
                int from = vertex;
                int closest = getClosestUnvisitedVertex(vertex);
                int distance = this.adjMatrix[from][closest];

                if (distance < closestDistance) {
                    closestFrom = from;
                    closestTo = closest;
                    closestDistance = distance;
                }
            }

            this.visited.add(closestTo);
            this.parent[closestTo] = closestFrom;
        }

        System.out.println("MST (Prims): ");
        for (int i = 0; i < this.parent.length; i++) {
            System.out.println("" + i + " " + this.parent[i]);
        }
    }

    private int getClosestUnvisitedVertex(int fromVertex) {
        int[] distances = this.adjMatrix[fromVertex];

        int closestVertex = -1;
        int shortestDistance = MAX;

        for (int j = 0; j < distances.length; j++) {
            if (j == fromVertex) {
                continue;
            }

            if (this.visited.contains(j)) {
                continue;
            }

            if (distances[j] < shortestDistance) {
                closestVertex = j;
                shortestDistance = distances[j];
            }
        }

        return closestVertex;
    }

    private void feedGraph(int[][] inputAdjMatrix) {
        this.adjMatrix = inputAdjMatrix;
        this.visited = new ArrayList<>();
        this.numVertices = this.adjMatrix.length;

        this.parent = new int[this.numVertices];
        for (int i = 0; i < this.numVertices; i++) {
            this.parent[i] = -1;
        }
    }

}
