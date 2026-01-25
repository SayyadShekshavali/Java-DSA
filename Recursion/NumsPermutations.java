import java.util.ArrayList;
import java.util.List;

public class NumsPermutations {

    public static void build(int[] nums, int i,
                             List<Integer> curr,
                             List<List<Integer>> result) {
        if (i == nums.length) {
            result.add(new ArrayList<>(curr)); 
            return;
        }

        curr.add(nums[i]);
        build(nums, i + 1, curr, result);
        curr.remove(curr.size() - 1);
        build(nums, i + 1, curr, result);
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3};

        List<List<Integer>> result = new ArrayList<>();
        build(nums, 0, new ArrayList<>(), result);


        for (List<Integer> subset : result) {
            System.out.println(subset);
        }
    }
}
