class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> workList = new ArrayList<>();
        backtrack(nums, 0, result, workList);
        return result;
    }
    private void backtrack(int[] nums, int startIndex, 
                        List<List<Integer>> result, List<Integer> workList) {
        result.add(new ArrayList<>(workList));

        for (int i = startIndex; i < nums.length; i++) {
            if (i > startIndex && nums[i] == nums[i-1])
                continue;
            workList.add(nums[i]);
            backtrack(nums, i + 1, result, workList);
            workList.remove(workList.size() - 1);
        }
    }
}
