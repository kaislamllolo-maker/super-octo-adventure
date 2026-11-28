import java.util.*;
public class qwertyUiopAZSXDCFVGBHNJMKL {
    Set<List<Integer>> ans = new HashSet<>();
    public List<List<Integer>> permute(int[] nums) {
        helper(0, nums, new ArrayList<>());
        return new ArrayList<>(ans);
    }
    private void helper(int idx, int[] nums, ArrayList<Integer> curr) {
        if (idx == nums.length) {
            ans.add(new ArrayList<>(curr));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (curr.contains(nums[i])) continue;
            curr.add(nums[i]);
            helper(idx + 1, nums, curr);
            curr.remove(curr.size() - 1);
        }
    }
}