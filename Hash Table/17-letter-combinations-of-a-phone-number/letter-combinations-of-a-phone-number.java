class Solution {
    public List<String> letterCombinations(String digits) {
        Map<Character, String> hm = new HashMap<>(Map.of(
            '2',"abc" ,
            '3',"def" ,
            '4',"ghi" ,
            '5',"jkl" ,
            '6',"mno" ,
            '7',"pqrs" ,
            '8',"tuv" ,
            '9',"wxyz" 
        ));
        List<String> result = new ArrayList<>();
        String s1 = hm.get(digits.charAt(0));
        for(int i=0; i<s1.length(); i++){
            result.add(Character.toString(s1.charAt(i)));
        }
        int j = 0, tempSize = 0; 
        String c1 = "";
        for(int i = 1; i<digits.length(); i++){
            tempSize = result.size();
            s1 = hm.get(digits.charAt(i));
            while(tempSize>0){
                c1 = result.remove(0);
                while(j<s1.length()){
                    result.add(c1+Character.toString(s1.charAt(j)));
                    j++;
                }
                tempSize--;
                j=0;
            }
        }
        return result;
    }
}