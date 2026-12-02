class Solution {
    public String minWindow(String s, String t) {
        int n1 = s.length(), n2 = t.length();
        int mlen = Integer.MAX_VALUE,l=0,cnt=0,sidx=-1;
        int[] hash = new int[256];
        for(int i=0;i<n2;i++){
            char ch = t.charAt(i);
            hash[ch]++;
        }

        for(int r=0;r<n1;r++){
            char ch = s.charAt(r);
            if(t.contains(String.valueOf(ch))){
                if(hash[ch]>=1) cnt++;
                hash[ch]--;
            }
            while(cnt == n2){
                int len = r - l + 1;
                if(mlen>len){
                    mlen = len;
                    sidx = l;
                }
                char ch1 = s.charAt(l);
                if(t.contains(String.valueOf(ch1))){
                    if(hash[ch1]>=0) cnt--;
                    hash[ch1]++;
                }
                l++;
            }
        }
        return (mlen == Integer.MAX_VALUE) ? "" : s.substring(sidx,sidx+mlen);
    }
}