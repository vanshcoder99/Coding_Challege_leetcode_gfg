class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] ans = new int[n-k+1];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> Integer.compare(b[0],a[0]));        
        for(int i=0;i<k;i++){
            pq.offer(new int[]{nums[i],i});
        }
        ans[0] = pq.peek()[0];
        int j = 1;
        for(int i=k;i<n;i++){
            while(!pq.isEmpty() && pq.peek()[1]<=i-k){
                pq.poll();
            }
            pq.offer(new int[]{nums[i],i});
            ans[j++] = pq.peek()[0];
        }
        return ans;
    }
}