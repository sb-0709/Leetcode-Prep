class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> triplets = new ArrayList<>();
        Arrays.sort(nums);
        if(nums[0]>0 || nums.length<3){
            return triplets;
        }
        //-4,-1,-1,0,1,2
        int sum = 0;
        int j=1, k=nums.length-1;
        // System.out.println(Arrays.toString(nums));
        for(int i = 0; i < nums.length-2; i++){
            if(nums[i]>0){
                break;
            }
            j = i+1; k = nums.length-1;
            // System.out.println("i: "+i+ " j: "+j+" k: "+k);
            if(i>0 && nums[i]==nums[i-1]){
                continue;
            } 
            //-1,0,0,1
            while(j<k){
                sum = nums[i] + nums[j] + nums[k];
                if(sum == 0){
                    triplets.add(new ArrayList<>(List.of(nums[i],nums[j],nums[k])));
                    j++; k--;
                    while(j<k && nums[j]==nums[j-1]) j++;
                    while(k!=nums.length-1 && j<k && nums[k]==nums[k+1]) k--;
                    continue;
                }
                else if(sum<0){
                    j++;
                }
                else{
                    k--;
                }
            }
        }
        return triplets;
    }
}