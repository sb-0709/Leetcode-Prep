class Solution {
    public int myAtoi(String s) {
        s=s.stripLeading();
        if(s.length()==0){
            return 0;
        }
        int i = 0;
        boolean isNegate = false;
        if(s.charAt(0)=='-'){
            isNegate = true;
            i++;
        }
        else if(s.charAt(0) == '+'){
            i++;
        }
        long number = 0;
        int digit = 0;

        while(i<s.length()){
            digit = s.charAt(i)-'0';
            if(digit>=0 && digit<=9){
                number = number*10 + digit;
                if(isNegate && -number<Integer.MIN_VALUE){
                    return Integer.MIN_VALUE;
                }
                else if(!isNegate && number>Integer.MAX_VALUE){
                    return Integer.MAX_VALUE;
                }
                i++;
            }
            else{
                break;
            }
        }
        if(isNegate){
            number = number*-1;
        }
        return (int)number;
    }
}