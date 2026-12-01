class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n1 = s1.length(),n2 = s2.length();
        if(n1>n2) return false;

        int[] hash1 = new int[26];
        for(int r=0;r<n1;r++){
            char ch = s1.charAt(r);
            hash1[ch-'a']++;
        } 

        int[] hash2 = new int[26];
        for(int r=0;r<n1;r++){
            char ch = s2.charAt(r);
            hash2[ch-'a']++;
        } 
        if(Arrays.equals(hash1,hash2)) return true;

        for(int i=n1;i<n2;i++){    
            char ch1 = s2.charAt(i);
            char ch2 = s2.charAt(i-n1);
            hash2[ch1-'a']++;
            hash2[ch2-'a']--;
            if(Arrays.equals(hash1,hash2)) return true;
        }
        return false;
    }
}