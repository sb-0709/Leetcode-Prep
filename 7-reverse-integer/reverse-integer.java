class Solution {
    public int reverse(int x) {
        int a = 0;
        int ans = 0;
        while(x!=0){
            a = x%10;
            x = x/10; 
            if(ans<Integer.MIN_VALUE/10 || ans>Integer.MAX_VALUE/10){
                return 0;
            } 
            ans = ans * 10 + a; 
        }
        return ans;
    }
}