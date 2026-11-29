package arrays;

import java.util.Arrays;

public class minSubArrayLen {

    public static void main(String[] args) {
        System.out.println( minSubArrayLen(7,new int[]{2,3,1,2,4,3}));
    }

    public static int minSubArrayLen(int target, int[] nums) {
        int start = 0;
        int end = -1;
        int minLen = Integer.MAX_VALUE;

        int runningSum = 0;

        while (end < nums.length ) {

            System.out.println("start: " + start + " end: " + end + " runningSum: " + runningSum);
            if (runningSum >= target) {
                if ((end - start  + 1) < minLen) {
                    minLen = end - start + 1;
                    runningSum -= nums[start];
                    start = start + 1;
                }else{
                    runningSum -= nums[start];
                    start = start + 1;
                }
            } else {
                if(end == nums.length -1 ) break;
                end++;
                runningSum += nums[end];
            }
        }
        if (runningSum >= target) {
            if ((end - start + 1) < minLen) {
                minLen = end - start + 1;
            }
        }
        return minLen == Integer.MAX_VALUE ? 0 : minLen;
    }
}
