class Solution {
    public int characterReplacement(String s, int k) {
        int n = s.length();
        int mfreq = 0, mcnt = 0,l=0;
        int[] hash = new int[26];
        for(int r=0;r<n;r++){
            char ch = s.charAt(r);
            hash[ch-'A']++;
            mfreq = Math.max(mfreq,hash[ch-'A']);
            while((r-l+1)-mfreq > k){
                char ch1 = s.charAt(l);
                hash[ch1-'A']--;
                mfreq = 0;
                for(int i=0;i<26;i++){
                    mfreq = Math.max(mfreq,hash[i]);
                }
                l++;
            }
            mcnt = Math.max(mcnt,(r-l+1));
            
        }
        return mcnt;
    }
}