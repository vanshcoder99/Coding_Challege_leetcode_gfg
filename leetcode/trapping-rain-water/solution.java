class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int tw = 0;
        int[] suff = new int[n];
        suff[n-1] = height[n-1];
        for(int i=n-2;i>=0;i--){
            suff[i] = Math.max(height[i],suff[i+1]);
        }
        int pref = 0;
        for(int i=0;i<n;i++){
            int val = height[i];
            pref = Math.max(pref,val);
            if(suff[i]>val && pref>val){
                tw+=(Math.min(suff[i],pref)-val);
            }
        }
        return tw;
    }
}