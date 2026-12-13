class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int n = heights.length,m = heights[0].length;
        Set<List<Integer>> st = new HashSet<>();
        Queue<List<Integer>> q = new LinkedList<>();
        for(int i=0;i<m;i++){
            List<Integer> list= new ArrayList<>(Arrays.asList(0,i));
            if(!st.contains(list)) q.offer(list);
            st.add(list);
        }
        for(int i=0;i<n;i++){
            List<Integer> list= new ArrayList<>(Arrays.asList(i,0));
            if(!st.contains(list)) q.offer(list);
            st.add(list);
        }
        int[] delrow = {-1,0,1,0};
        int[] delcol = {0,1,0,-1};
        while(!q.isEmpty()){
            int r = q.peek().get(0),c = q.peek().get(1);
            int curr = heights[r][c];
            q.poll();
            for(int i=0;i<4;i++){
                int nr = r + delrow[i];
                int nc = c + delcol[i];
                if(nr>=0 && nc>=0 && nr<n && nc<m && heights[nr][nc] >= curr && !st.contains(Arrays.asList(nr,nc))){
                    List<Integer> list= new ArrayList<>(Arrays.asList(nr,nc));
                    st.add(list);
                    q.offer(list);
                }
            } 
        }
        
        List<List<Integer>> ans = new ArrayList<>();
        Set<List<Integer>> st1 = new HashSet<>();
        q = new LinkedList<>();
        for(int i=0;i<m;i++){
            List<Integer> list= new ArrayList<>(Arrays.asList(n-1,i));
            if(!st1.contains(list)) q.offer(list);
            st1.add(list);
        }
        for(int i=0;i<n;i++){
            List<Integer> list= new ArrayList<>(Arrays.asList(i,m-1));
            if(!st1.contains(list)) q.offer(list);
            st1.add(list);
        }
        while(!q.isEmpty()){
            List<Integer> list1 = q.poll();
            if(st.contains(list1)) ans.add(list1);
            int r = list1.get(0), c = list1.get(1);
            int curr = heights[r][c];
            for(int i=0;i<4;i++){
                int nr = r + delrow[i];
                int nc = c + delcol[i];
                if(nr>=0 && nc>=0 && nr<n && nc<m && heights[nr][nc] >= curr && !st1.contains(Arrays.asList(nr,nc))){
                    List<Integer> list= new ArrayList<>(Arrays.asList(nr,nc));
                    st1.add(list);
                    q.offer(list);
                }
            } 
        }
        return ans;
    }
}