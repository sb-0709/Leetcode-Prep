class Solution {
    public int maxArea(int[] height) {
        int i =0,j=height.length-1, area =0, temp =0;
        while(i<j){
            temp = (j-i) * Math.min(height[i],height[j]);
            if(temp>area) area = temp;
            if(height[i]<height[j]){
                i++;
            }
            else{
                j--;
            }
        }
        return area;
    }
}