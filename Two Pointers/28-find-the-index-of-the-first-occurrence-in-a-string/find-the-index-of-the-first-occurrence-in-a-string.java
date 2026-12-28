class Solution {
    public int strStr(String haystack, String needle) {
        if(haystack.length()<needle.length()){
            return -1;
        }
        int j=0; 
        for(int i=0 ; i<=haystack.length()-needle.length(); i++){
            if(haystack.charAt(i) != needle.charAt(j)){
                continue;
            }
            else{
                while(j<needle.length()){
                    if(haystack.charAt(i+j) == needle.charAt(j)){
                        j++;
                        System.out.println("here");
                    }
                    else{
                        j=0; break;
                    }
                    if (j==needle.length()) return i;
                }
            }            
        }
        return -1;
    }
}