package arrays;

public class MinimumMerged {

    public static void main(String[] args) {

    }

    public int minMergedInteger(int[] nums) {

        int min = Integer.MAX_VALUE;

        int arrayLen = nums.length;
        int i = 0;
        StringBuilder numStr = new StringBuilder();
        while(i < arrayLen) {

            numStr.append(nums[i]).append(nums[i + 1]);
            int num = Integer.parseInt(numStr.toString());
            if (num < min) {
                min = num;
            }
            i = i + 2;
            numStr = new StringBuilder();
        }

        return min;
    }
}
