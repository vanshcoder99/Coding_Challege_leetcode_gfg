class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int tw = 0, i=0,j=n-1;
        int lmax = -1, rmax = -1;
        while(i<j){
            int val1 = height[i],val2 = height[j];
            if(val1<=val2){
                if(lmax>val1){
                    tw+=(lmax-val1);
                }
                else lmax = val1;
                i++;
            }
            else{
                if(rmax>val2){
                    tw+=(rmax-val2);
                }
                else rmax = val2;
                j--;
            }
        }
        return tw;
    }
}