package greedy;

public class JumpGameII {


    public static void main(String[] args) {

        int[] nums = new int[]{2, 3, 1, 1, 4};
        System.out.println(jump(nums));

    }

    public static int jump(int[] nums) {

        int jumps = 0;
        int indexToReach = nums.length - 1;
        if(indexToReach <= 1) return 0;
        int currentIndex = 0;
        int maxIndexReached = 0;
        int nextIndex = 0;
        int[] numsMaxReached = new int[nums.length];




        for(int i = 0; i < nums.length - 1; i++) {
            numsMaxReached[i] = i + nums[i];
        }


        while(currentIndex < indexToReach) {

            jumps++;






        }







        return jumps;
    }
}
