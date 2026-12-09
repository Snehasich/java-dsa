package easy;

import java.util.Arrays;

class Count_Subarray_3392 {

    public static void main(String[] args) {
        int[] nums = {1,2,1,4,1};

        System.out.println(countSubarrays(nums));
    }

    static int countSubarrays(int[] nums) {
        int count = 0;

        for(int i=1; i<nums.length-1; i++) {
            if((nums[i-1] + nums[i+1]) * 2 == nums[i]) {
                count++;
            }
        }

        return count;
    }
}