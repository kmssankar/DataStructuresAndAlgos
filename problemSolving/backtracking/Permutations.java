package backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Permutations {

    public static void main(String[] args) {

    }

    public List<List<Integer>> permute(int[] nums) {
       List<List<Integer>> result = new ArrayList<>();

       //backtrack();

       return result;
    }

    public void backtrack(Integer [] nums, int size,  List<List<Integer>> result) {
        if (size == nums.length) {
           result.add(Arrays.asList(nums));
        }

        backtrack(nums, size, result);
    }
}
