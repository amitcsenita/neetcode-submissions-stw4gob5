class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>>subsets = new ArrayList<>();
        List<Integer> currentSubset = new ArrayList<>();

        collectSubsets(nums, 0, currentSubset, subsets);
        return subsets;
    }

    void collectSubsets(int[] nums, int index, List<Integer>currentSubset, List<List<Integer>>subsets) {
        if (index == nums.length) {
            subsets.add(new ArrayList<>(currentSubset));
            return;
        }

        currentSubset.add(nums[index]);
        collectSubsets(nums, index+1, currentSubset, subsets);
        currentSubset.removeLast();
        while(index + 1 < nums.length && nums[index] == nums[index+1]) {
            index = index + 1;
        }
        collectSubsets(nums, index+1, currentSubset, subsets);

    }
}
