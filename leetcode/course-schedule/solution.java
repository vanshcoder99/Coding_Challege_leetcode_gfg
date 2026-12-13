class Solution {
    public boolean canFinish(int course, int[][] preq) {
        if(preq.length == 0) return true;
        int n = course;
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0;i<n;i++) adj.add(new ArrayList<>());
        int[] indeg = new int[n];
        for(var it : preq){
            int u = it[1], v = it[0];
            adj.get(u).add(v);
            indeg[v]++;
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i=0;i<n;i++){
            if(indeg[i] == 0) q.offer(i);
        }
        int cnt = 0;
        while(!q.isEmpty()){
            int node = q.poll();
            cnt++;
            for(var it : adj.get(node)){
                indeg[it]--;
                if(indeg[it] == 0) q.offer(it);
            }
        }

        if(cnt<n) return false;
        return true;
    }
}