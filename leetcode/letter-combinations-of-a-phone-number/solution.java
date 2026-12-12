class Solution {
    public void func(int i,int n,String s,String[] dial,String digits,List<String> ans) {
        if(s.length() == n){
            ans.add(s);
            return;
        }
        String str = dial[digits.charAt(i)-'0'];
        for(int j=0;j<str.length();j++){
            char ch = str.charAt(j);
            func(i+1,n,s+ch,dial,digits,ans);
        }
    }
    public List<String> letterCombinations(String digits) {
        int n = digits.length();
        String[] dial = {"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
        List<String> ans = new ArrayList<>();
        func(0,n,"",dial,digits,ans);
        return ans;
    }
}