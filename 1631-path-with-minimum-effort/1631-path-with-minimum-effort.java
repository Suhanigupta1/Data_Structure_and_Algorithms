import java.util.*;

class Solution {
    class Edge {
        int u;
        int v;
        int w;

        Edge(int u, int v, int w) {
            this.u = u;
            this.v = v;
            this.w = w;
        }
    }

    class Pair implements Comparable<Pair> {
        int row;
        int col;
        int weight;

        Pair(int row, int col, int weight) {
            this.row = row;
            this.col = col;
            this.weight = weight;
        }

        @Override
        public int compareTo(Pair p2) {
            return Integer.compare(this.weight, p2.weight);
        }
    }

    public int minimumEffortPath(int[][] heights) {

        int row = heights.length;
        int col = heights[0].length;

        List<List<List<Edge>>> adj = new ArrayList<>();

        int[][] directions = {
            {0, 1}, {1, 0}, {-1, 0}, {0, -1}
        };

        // Initialize adjacency list
        for (int i = 0; i < row; i++) {
            adj.add(new ArrayList<>());

            for (int j = 0; j < col; j++) {
                adj.get(i).add(new ArrayList<>());
            }
        }

        // Create adjacency list
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {

                for (int[] dir : directions) {
                    int newRow = i + dir[0];
                    int newCol = j + dir[1];

                    if (newRow >= 0 && newRow < row &&
                        newCol >= 0 && newCol < col) {

                        int weight = Math.abs(
                            heights[i][j] - heights[newRow][newCol]
                        );

                        adj.get(i).get(j).add(
                            new Edge(newRow, newCol, weight)
                        );
                    }
                }
            }
        }

        // Initialize effort matrix
        int[][] effort = new int[row][col];

        for (int i = 0; i < row; i++) {
            Arrays.fill(effort[i], Integer.MAX_VALUE);
        }

        PriorityQueue<Pair> pq = new PriorityQueue<>();

        effort[0][0] = 0;
        pq.add(new Pair(0, 0, 0));

        // Modified Dijkstra's algorithm
        while (!pq.isEmpty()) {

            Pair p = pq.poll();

            int r = p.row;
            int c = p.col;
            int currentEffort = p.weight;

            // Skip outdated entries
            if (currentEffort > effort[r][c]) {
                continue;
            }

            // Destination reached
            if (r == row - 1 && c == col - 1) {
                return currentEffort;
            }

            for (Edge e : adj.get(r).get(c)) {

                int newRow = e.u;
                int newCol = e.v;
                int weight = e.w;

                int newEffort = Math.max(currentEffort, weight);

                // Relaxation condition
                if (newEffort < effort[newRow][newCol]) {

                    effort[newRow][newCol] = newEffort;

                    pq.add(new Pair(newRow, newCol, newEffort));
                }
            }
        }

        return -1;
    }
}