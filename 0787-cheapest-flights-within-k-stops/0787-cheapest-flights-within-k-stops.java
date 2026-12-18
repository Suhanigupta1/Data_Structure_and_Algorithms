import java.util.*;

class Solution {
    class Edge {
        int source;
        int dest;
        int price;

        Edge(int source, int dest, int price) {
            this.source = source;
            this.dest = dest;
            this.price = price;
        }
    }

    class Pair implements Comparable<Pair> {
        int node;
        int weight;
        int stops;

        Pair(int node, int weight, int stops) {
            this.node = node;
            this.weight = weight;
            this.stops = stops;
        }

        @Override
        public int compareTo(Pair p2) {
            return Integer.compare(this.stops, p2.stops);
        }
    }

    public int findCheapestPrice(int n, int[][] flights,
                                 int src, int dst, int k) {

        List<List<Edge>> ls = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            ls.add(new ArrayList<>());
        }

        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);

        for (int[] flight : flights) {
            int source = flight[0];
            int dest = flight[1];
            int price = flight[2];

            ls.get(source).add(new Edge(source, dest, price));
        }

        PriorityQueue<Pair> pq = new PriorityQueue<>();

        pq.add(new Pair(src, 0, 0));
        dist[src] = 0;

        while (!pq.isEmpty()) {
            Pair p = pq.remove();

            int node = p.node;
            int stops = p.stops;
            int weight = p.weight;

            if (stops > k) {
                continue;
            }

            for (Edge v : ls.get(node)) {
                int dest = v.dest;
                int price = v.price;

                if (weight + price < dist[dest]) {
                    dist[dest] = weight + price;

                    pq.add(new Pair(dest, dist[dest], stops + 1));
                }
            }
        }

        return dist[dst] == Integer.MAX_VALUE ? -1 : dist[dst];
    }
}