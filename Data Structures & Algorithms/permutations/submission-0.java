class Solution {
    public List<List<Integer>> permute(int[] nums) {
        boolean[] used = new boolean[nums.length];
        List<Integer> workList = new ArrayList<>();
        List<List<Integer>> result = new ArrayList<>();

        backtrack(nums, used, workList, result);
        return result;
    }

    private void backtrack(int[] nums, boolean[] used, 
                        List<Integer> workList, List<List<Integer>> result) {
        if (workList.size() == nums.length)
        {
            result.add(new ArrayList<>(workList));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (used[i])
                continue;
            
            workList.add(nums[i]);
            used[i] = true;

            backtrack(nums, used, workList, result);

            workList.remove(workList.size() - 1);
            used[i] = false;
        }
    }
}
