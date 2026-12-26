class Solution {
    List<String> ans = new ArrayList<>();
    public List<String> generateParenthesis(int n) {
        getCombinations("", n, 0, 0);
        return ans;
    }

    public void getCombinations(String s, int n, int l, int r){
        if(l==n && r==n){
            ans.add(s);
            return;
        }
        if(l<n){
            getCombinations(s+"(", n, l+1, r);
        }
        if(r<l){
            getCombinations(s+")", n, l, r+1);
        }
    }
}