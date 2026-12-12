class Solution {
    public boolean isPalindrome(String s, int i,int j){
        while(i<j){
            if(s.charAt(i) != s.charAt(j)) return false;
            i++;
            j--;
        }
        return true;
    }
    public void func(int i,int n,String s,List<String> list,List<List<String>> ans) {
        if(i == n){
            ans.add(new ArrayList<>(list));
            return;
        }
        for(int k=i;k<n;k++){
            if(isPalindrome(s,i,k)){
                list.add(s.substring(i,k+1));
                func(k+1,n,s,list,ans);
                list.remove(list.size()-1);
            }
        }
    }
    public List<List<String>> partition(String s) {
        int n = s.length();
        List<List<String>> ans = new ArrayList<>();
        List<String> list = new ArrayList<>();
        func(0,n,s,list,ans);
        return ans;
    }
}