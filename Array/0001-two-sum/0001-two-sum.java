class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> hm = new HashMap<>();
        for(int i = 0; i< nums.length; i++){
            int comp = target - nums[i];
            if(hm.containsKey(comp)){
                return new int[]{i,hm.get(comp)};
            }
            else{
                hm.put(nums[i],i);
            }
        }
        return new int[2];
        

        // Arrays.sort(nums);
        // int i = 0, j = nums.length-1;
        // while(j>=i){
        //     if(nums[j]>target){
        //         j--;
        //         continue;
        //     }
        //     else if(nums[i]!=(target-nums[j])){
        //         i++;
        //         continue;
        //     }
        //     else if((nums[i] + nums[j]) == target){
        //         break;
        //     }
        // }
        // return new int[]{i,j};
    }
}