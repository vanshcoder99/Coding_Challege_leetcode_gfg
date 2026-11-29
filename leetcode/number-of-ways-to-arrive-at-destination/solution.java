class Solution {
    public int countPaths(int n, int[][] roads) {
        List<List<int[]>> adj = new ArrayList<>();
        for(int i=0;i<n;i++) adj.add(new ArrayList<>());
        for(var it : roads){
            int u = it[0], v = it[1], wt = it[2];
            adj.get(u).add(new int[]{v,wt});
            adj.get(v).add(new int[]{u,wt});
        }
        PriorityQueue<long[]> pq = new PriorityQueue<>((a,b) -> Long.compare(a[0],b[0]));
        pq.offer(new long[]{0,0});
        long[] dist = new long[n];
        Arrays.fill(dist,Long.MAX_VALUE);
        dist[0] = 0;
        int[] ways = new int[n];
        ways[0] = 1;
        int mod = (int)(1e9+7);
        while(!pq.isEmpty()){
            long[] arr = pq.poll();
            long d = arr[0];
            int node = (int)arr[1];
            for(var it : adj.get(node)){
                int newnode = it[0], wt = it[1];
                if(wt + d < dist[newnode]){
                    dist[newnode] = wt + d;
                    pq.offer(new long[]{dist[newnode],newnode});
                    ways[newnode] = ways[node]%mod;
                }
                else if(wt + d == dist[newnode]){
                    ways[newnode] =  (ways[newnode] + ways[node]) % mod;
                }
            }
        }
        int ans = ways[n-1];
        if(ans == Integer.MAX_VALUE) return -1;
        return (ans%mod);
    }
}