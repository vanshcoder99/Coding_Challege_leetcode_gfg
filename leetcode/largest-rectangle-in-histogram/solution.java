class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        int area = 0;
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<n;i++){
            while(!st.isEmpty() && heights[i]<=heights[st.peek()]){
                int idx = st.pop();
                int pse = (!st.isEmpty()) ? st.peek() : -1;
                area = Math.max(area,(i-pse-1)*heights[idx]);
            }
            st.push(i);
        }
        while(!st.isEmpty()){
            int idx = st.pop();
            int pse = (!st.isEmpty()) ? st.peek() : -1;
            area = Math.max(area,(n-pse-1)*heights[idx]);
        }
        return area;
    }
}