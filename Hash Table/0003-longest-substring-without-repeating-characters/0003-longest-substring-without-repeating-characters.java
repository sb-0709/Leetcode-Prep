class Solution {
    public int lengthOfLongestSubstring(String s) {
        if(s.length()<=1){
            return s.length();
        }
        HashSet<Character> hs = new LinkedHashSet<>();
        int maxLen = 0, i=0, j=0, temp = 0;
        while(i!= s.length() && j!=s.length()){
            if(hs.contains(s.charAt(j))){
                i++;
                j=i;
                hs = new LinkedHashSet<>();
                if(maxLen<temp) maxLen = temp;
                temp = 0;
                continue;
            }
            hs.add(s.charAt(j));
            temp++;
            j++;
        }
        if(maxLen<temp) maxLen = temp;
        return maxLen;
    }
}