class Solution {
    public String convert(String s, int numRows) {
        if(s.length()<2){
            return s;
        }
        if(numRows==1){
            return s;
        }

        String ans = "";
        String[] temp = new String[numRows];
        Arrays.fill(temp, "");
        int k = 0, j=0;
        boolean change = false;

        while(j<numRows && k<s.length()){
            temp[j] = temp[j] + s.charAt(k);
            k++;
            if(change){
                j--;
            }
            else{
                j++;
            }
            if(j==numRows-1 || j==0){
                change = !change;
            }
        }
        for(int i=0;i<numRows;i++){
            ans = ans+temp[i];
        }
        // System.out.println(Arrays.toString(temp));
        return ans;
    }
}