class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        Map<Integer, ArrayList<Node> >adj = new HashMap<Integer, ArrayList<Node>>();

        for(int i=0;i<flights.length; i++) {
            int u = flights[i][0];
            int v = flights[i][1];
            int price = flights[i][2];
            adj.putIfAbsent(u, new ArrayList<>());
            adj.get(u).add(new Node(v, price));
        }

        PriorityQueue<Graph> maxHeap = new PriorityQueue<>();
        int[] dist = new int[n+1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        maxHeap.offer(new Graph(src, 0, k+1));
        dist[src] = 0;
        while(maxHeap.size() > 0) {
            Graph cur = maxHeap.poll();
            if (adj.get(cur.node) == null) {
                continue;
            }
            ArrayList<Node> next = adj.get(cur.node);
            for(int i = 0; i<next.size(); i++) {
                int v = next.get(i).u;
                int price = next.get(i).price;
                if (cur.step > 0 && dist[v] > price + dist[cur.node]) {
                    dist[v] = price + cur.price;
                    maxHeap.offer(new Graph(v, dist[v], cur.step - 1));
                }
            }
        }
        if (dist[dst] == Integer.MAX_VALUE) {
            return -1; 
        }
        return dist[dst];
    }

    private static class Graph implements Comparable<Graph>{
        int node;
        int price;
        int step;
        public Graph(int node, int price, int step) {
            this.node = node;
            this.price = price;
            this.step = step;
        }
        public int compareTo(Graph other) {
            return other.price - this.price;
        }
    }
    private static class Node {
        int u;
        int price;
        public Node(int u, int price) {
            this.u = u;
            this.price = price;
        }
    }

}