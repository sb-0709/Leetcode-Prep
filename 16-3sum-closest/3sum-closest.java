class Solution {
    public int threeSumClosest(int[] nums, int target) {
        if(nums.length == 3){
            return nums[0]+nums[1]+nums[2];
        }
        Arrays.sort(nums);
        //-4,-1,1,2
        int j = 1, k= nums.length-1, sum =0, ans = nums[0]+nums[1]+nums[2];
        for (int i=0; i<nums.length-2; i++){
            j = i+1; k = nums.length-1;
            while(j<k){
                sum = nums[i]+nums[j]+nums[k];
                if(sum == target){
                    return sum;
                }
                if(Math.abs(target-sum)<Math.abs(target-ans)){
                    // System.out.println("i: "+i+" j: "+j+" k: "+k);
                    ans = sum;
                }
                if(sum<target){
                    j++;
                }
                else{
                    k--;
                }
            }
        }
        return ans;
    }
}