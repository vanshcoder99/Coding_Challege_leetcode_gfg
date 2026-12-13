class Solution {
    public int[] findOrder(int n, int[][] preq) {
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0;i<n;i++) adj.add(new ArrayList<>());
        int[] indeg = new int[n];
        for(var it : preq){
            int u = it[1],v = it[0];
            indeg[v]++;
            adj.get(u).add(v);
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i=0;i<n;i++){
            if(indeg[i] == 0){
                q.offer(i);
            }
        }
        List<Integer> list = new ArrayList<>();
        while(!q.isEmpty()){
            int node = q.poll();
            list.add(node);
            for(var it : adj.get(node)){
                indeg[it]--;
                if(indeg[it] == 0) q.offer(it);
            }
        }
        int size = list.size();
        if(size<n) return new int[]{};
        int[] topo = new int[size];
        for(int i=0;i<size;i++){
            topo[i] = list.get(i);
        }
        return topo;
    }
}