class Solution {
    public String minWindow(String s, String t) {
        int n = s.length(),m = t.length();
        int len = 0, min = Integer.MAX_VALUE,l=0;
        int[] hash = new int[256];
        for(int i=0;i<m;i++){
            char ch = t.charAt(i);
            hash[ch]++;
        }
        StringBuilder ans = new StringBuilder();
        int st = -1;
        for(int r=0;r<n;r++){
            char ch = s.charAt(r);
            if(t.contains(String.valueOf(ch))){
                if(hash[ch]>=1) len++;
                hash[ch]--;
            }
            while(len == m && l<n){
                if((r-l+1)<min){
                    min = r-l+1;
                    st = l;
                }
                char ch1 = s.charAt(l);
                if(t.contains(String.valueOf(ch1))){
                    if(hash[ch1]==0) len--;
                    hash[ch1]++;
                }
                l++;
            }
        }
        if(st != -1) ans = new StringBuilder(s.substring(st,st+min));
        return ans.toString();
    }
}