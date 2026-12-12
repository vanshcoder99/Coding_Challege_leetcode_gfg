class Solution {
    public void func(int op,int cl,int n,String s,List<String> ans) {
        if((op+cl)/2 == n && op == cl){
            ans.add(s);
            return;
        }
        if(op<n) func(op+1,cl,n,s+'(',ans);
        if(op>cl) func(op,cl+1,n,s+')',ans);
    }
    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();
        func(0,0,n,"",ans);
        return ans;
    }
}