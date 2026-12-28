class Solution {
    public int removeDuplicates(int[] nums) {
        if(nums.length==1){
            return 1;
        }
        int j = 1;
        for(int i = 1; i<nums.length; i++){
            if(nums[i-1] == nums[i]){
                continue;
            }
            else{
                nums[j] = nums[i];
                j++;
            }
        }
        return j;
    }
}