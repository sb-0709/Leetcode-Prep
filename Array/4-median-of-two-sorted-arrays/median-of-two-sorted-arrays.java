class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int n1 = nums1.length, n2 = nums2.length, temp =0;
        if(n2<n1){
            return findMedianSortedArrays(nums2,nums1);
        }
        int med = nums1.length + nums2.length;
        double ans = 0;
            //[1,2|4]
            //[3|5,6]
        int low = 0, high = n1, half = (n1+n2+1)/2;
        int m1, m2;
        while(low<=high){
            m1 = (high+low)/2;
            m2 = half-m1;
            int l1 = (m1==0)?Integer.MIN_VALUE : nums1[m1-1];
            int r1 = (m1==n1)?Integer.MAX_VALUE : nums1[m1];
            int l2 = (m2==0)?Integer.MIN_VALUE : nums2[m2-1];
            int r2 = (m2==n2)?Integer.MAX_VALUE : nums2[m2];
            if(l1<=r2 && r1>=l2){
                ans = getMedian(med, Math.max(l1,l2), Math.min(r1,r2));
                break;
            }
            else if(r1<l2){
                low = m1+1;
            }
            else if(l1>r2){
                high = m1-1;
            }
        }
        return ans;
        // else{
        //     ArrayList<Integer> arr = new ArrayList<>();
        //     int i = 0, j=0;
        //     while(i<n1 && j<n2){
        //         if(arr.size()==med){
        //             break;
        //         }
        //         if(nums1[i]<=nums2[j]){
        //             arr.add(nums1[i]);
        //             i++;
        //         }
        //         else{
        //             arr.add(nums2[j]);
        //             j++;
        //         }
        //     }
        //     ans = getMedian(med, arr.get(med-1), arr.get(med-2));
        // }
        // return ans;
    }

    public double getMedian(int med, int val1, int val2){
        double ans = 0;
        if((med)%2 == 0){
            ans = (double)(val1 + val2)/2;
        }
        else ans = (double)val1;
        return ans;
    }

        // public double getMedian(int med, ArrayList<Integer> arr){
    //     double ans = 0;
    //     if((med-1)%2 == 0){
    //         ans = (double)(arr.get(med-2) + arr.get(med-1))/2;
    //     }
    //     else ans = (double)arr.get(med-1);
    //     return ans;
    // }
}