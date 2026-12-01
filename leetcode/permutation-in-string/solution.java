class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n1 = s1.length(),n2 = s2.length();
        if(n1>n2) return false;
        
        for(int i=0;i<n2;i++){
            int[] hash = new int[26];
            for(int r=0;r<n1;r++){
                char ch = s1.charAt(r);
                hash[ch-'a']++;
            }
            int j = 0,k=i;
            while(j<n1 && k<n2){
                char ch = s2.charAt(k);
                hash[ch-'a']--;
                j++;
                k++;
            }
            boolean flag = true;
            for(int r=0;r<n1;r++){
                char ch = s1.charAt(r);
                if(hash[ch-'a'] != 0){
                    flag = false;
                    break;
                }
            }
            if(flag) return true;

        }
        return false;
    }
}