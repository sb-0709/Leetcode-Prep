class Solution {
    public String longestCommonPrefix(String[] strs) {
        if(strs.length<2){
            return strs[0];
        }
        Arrays.sort(strs);
        String s1 = strs[0];
        String s2 = strs[strs.length-1];
        String substr = "";
        for(int i = 0; i<s1.length(); i++){
            if(s1.charAt(i)!=s2.charAt(i)){
                break;
            }
            substr += s1.charAt(i);
        }
        return substr;
    }
}