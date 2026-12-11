class Solution {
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
        int[] nse = funcnse(heights,n);
        int area = 0;
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<n;i++){
            int pse = -1;
            while(!st.isEmpty() && heights[i]<=heights[st.peek()]){
                st.pop();
            }
            pse = (st.isEmpty()) ? -1 : st.peek();
            area = Math.max(area,(nse[i]-pse-1)*heights[i]);
            st.push(i);
        }
        return area;
    }
}