package com.smc.algosandds.graphs.mst;

import java.util.*;

/**
 * @author seshu
 */
public class KruskalsAlgo {

    public static final int MAX = Integer.MAX_VALUE;
    private int numRows;
    private int numColumns;

    private final List<Edge> adjList = new ArrayList<>();
    private final List<Set> sets = new ArrayList<>();

    // To locate sets quickly
    private final Map<Integer, Set> map = new HashMap<>();

    public static void main(String[] args) {
        KruskalsAlgo algo = new KruskalsAlgo();

        int[][] adjMatrix = {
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

        algo.feedGraph(adjMatrix);
        algo.run();
    }

    private void run() {
        for (Edge shortestEdge : this.adjList) {
            Set uSet = this.map.get(shortestEdge.from);
            Set vSet = this.map.get(shortestEdge.to);

            if (uSet.equals(vSet)) {
                continue;
            }

            uSet.addAll(vSet);
            this.sets.remove(vSet);

            this.map.put(shortestEdge.to, uSet);
            this.map.put(shortestEdge.from, uSet);
            System.out.println("Added Edge '" + shortestEdge.from + "-" + shortestEdge.to + "'");
        }
    }

    private void feedGraph(int[][] adjMatrix) {
        this.numRows = adjMatrix.length;
        this.numColumns = adjMatrix[0].length;
        toSortedAdjList(adjMatrix);

        for (int i = 0; i < this.numRows; i++) {
            Set<Integer> set = new HashSet<>();
            set.add(i);
            this.map.put(i, set);
        }
    }

    private void toSortedAdjList(int[][] adjMatrix) {
        for (int i = 0; i < this.numRows; i++) {
            for (int j = i + 1; j < this.numColumns; j++) {
                Edge e = new Edge(i, j, adjMatrix[i][j]);
                this.adjList.add(e);
            }
        }

        Collections.sort(this.adjList);
    }
}

class Edge implements Comparable<Edge> {
    int from;
    int to;
    int distance;

    public Edge(int i, int j, int distance) {
        this.from = i;
        this.to = j;
        this.distance = distance;
    }

    @Override
    public int compareTo(Edge thatEdge) {
        if (thatEdge == null) {
            return -1;
        }

        return this.distance < thatEdge.distance ? -1 : ((this.distance == thatEdge.distance) ? 0 : 1);
    }
}
