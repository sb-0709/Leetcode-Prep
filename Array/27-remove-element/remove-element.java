class Solution {
    public int removeElement(int[] nums, int val) {
        // Arrays.sort(nums);
        int[] temp = new int[nums.length];
        int j = 0;
        for(int i = 0; i<nums.length; i++){
            if(nums[i]!=val) {
                temp[j] = nums[i];
                j++;
            }
        }
        for(int x = 0;x<temp.length; x++){
            nums[x] = temp[x];
        }
        return j;
    }
}