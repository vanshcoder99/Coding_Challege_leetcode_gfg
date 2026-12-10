class Solution {
    public int[] funcpse(int[] nums,int n) {
        int[] pse = new int[n];
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<n;i++){
            while(!st.isEmpty() && nums[i]<=nums[st.peek()]){
                st.pop();
            }
            pse[i] = (st.isEmpty()) ? -1 : st.peek();
            st.push(i);
        }
        return pse;
    }
    public int[] funcnse(int[] nums,int n) {
        int[] nse = new int[n];
        Stack<Integer> st = new Stack<>();
        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty() && nums[i]<=nums[st.peek()]){
                st.pop();
            }
            nse[i] = (st.isEmpty()) ? n : st.peek();
            st.push(i);
        }
        return nse;
    }
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        int[] pse = funcpse(heights,n);
        int[] nse = funcnse(heights,n);
        int area = 0;
        for(int i=0;i<n;i++){
            area = Math.max(area,(nse[i]-pse[i]-1)*heights[i]);
        }
        return area;
    }
}