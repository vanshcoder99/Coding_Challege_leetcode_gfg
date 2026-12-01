class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n1 = s1.length(),n2 = s2.length();
        if(n1>n2) return false;
        char[] arr1 = s1.toCharArray();
        Arrays.sort(arr1);
        s1 = new String(arr1);
        for(int i=0;i<n2;i++){    
            for(int j=i;j<n2;j++){
                if(j+n1>n2) break;
                else{
                    char[] arr2 = s2.substring(j,j+n1).toCharArray();
                    Arrays.sort(arr2);
                    String s = new String(arr2);
                    if(s.equals(s1)) return true;
                    else break;
                }
            }
        }
        return false;
    }
}