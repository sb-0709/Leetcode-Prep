class Solution {
    public String longestPalindrome(String s) {
        if(s.length()<2){
            return s;
        }
        // if(s.length()==2)
        String s1 = "", s2="";
        int maxLen = 0;
        String result = "";
        for(int i=0;i<s.length()-1;i++){
            s1 = getPalindrome(s,i,i);
            // System.out.println("s1: " + s1 + " i: " + i);
            if(s.charAt(i)==s.charAt(i+1)){
                s2 = getPalindrome(s,i,i+1);
                // System.out.println("s2: " + s1 + " i: " + i);
            }
            if(s1.length()>maxLen){
                maxLen = s1.length();
                result = s1;
            }
            if(s2.length()>maxLen){
                maxLen = s2.length();
                result = s2;
            }
        }
        return result;
    }

    public String getPalindrome(String s, int l, int r){
        String temp = "";
        while(l>=0 && r<=s.length()-1){
            if(s.charAt(l) != s.charAt(r)){
                break;
            }
            temp = s.substring(l,r+1);
            l--;
            r++;
        }
        // System.out.println("l: "+l+" r: "+r);
        return temp;
    }
}