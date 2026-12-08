class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> workList = new ArrayList<>();
        findList(nums,target,0,workList, result);
        return result;
    }

    private void findList (int[] arr, int target, int startIndex,
                                    List<Integer> workList, List<List<Integer>> result) {

        if (target == 0)
        {
            result.add(new ArrayList<>(workList));
            return;
        }
        if (target < 0)
            return;
        for (int i = startIndex; i < arr.length; i++)
        {
            workList.add(arr[i]);
            int newTarget = target - arr[i];
            findList(arr, newTarget, i, workList, result);
            workList.remove(workList.size() - 1);
        }

    }
}
