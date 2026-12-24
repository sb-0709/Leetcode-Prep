class Solution {
    public String intToRoman(int num) {
        Map<Integer, String> hm = new HashMap<>();
        hm.put(1000, "M");
        hm.put(900, "CM");
        hm.put(500, "D");
        hm.put(400, "CD");
        hm.put(100, "C");
        hm.put(90, "XC");
        hm.put(50, "L");
        hm.put(40, "XL");
        hm.put(10, "X");
        hm.put(9, "IX");
        hm.put(5, "V");
        hm.put(4, "IV");
        hm.put(1, "I");

        StringBuilder roman = new StringBuilder();
        int digit = 1;
        int rem = 0, i = 0, x = 0;

        while(num!=0){
            x = num % 10;
            rem = x * digit;
            num = num / 10;
            if(hm.containsKey(rem)){
                roman.insert(0, hm.get(rem));
            }
            else if(rem> (5 * digit)){
                roman.insert(0, hm.get(5*digit) + hm.get(1*digit).repeat(x-5));
            }
            else{
                roman.insert(0, hm.get(1*digit).repeat(x));
            }
            digit = digit*10;
            i++;
        }

        return roman.toString();
    }
}