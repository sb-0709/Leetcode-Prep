class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        if(nums.length<4){
            return result;
        }
        int j,k,m;
        long sum = 0;
        for(int i=0; i<nums.length-3; i++){
            if(i>0 && nums[i]==nums[i-1]) continue;
            j = i+1;
            
            while(j<nums.length-2){
                if(j>i+1 && nums[j] == nums[j-1]){
                    j++; continue;
                } 
                k = j+1; m = nums.length-1;
                while(k<m){
                    // System.out.println("i: "+i+" j: "+j+" k: "+k+" m: "+m);
                    sum = (long)nums[i]+nums[j]+nums[k]+nums[m];
                    if(sum == target){
                        result.add(new ArrayList<>(List.of(nums[i], nums[j], nums[k], nums[m])));
                        k++; m--;
                        while(k<m && nums[k-1]==nums[k]) k++;
                        while(k<m && nums[m+1] == nums[m]) m--;
                    }
                    else if(sum <target) k++;
                    else m--;
                }
                j++;
            }
        }
        return result;
    }
}