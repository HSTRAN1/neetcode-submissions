class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<Integer> sizeList = new ArrayList<>();
        List<List<Integer>> result = new ArrayList<>();

        for (int size = 0; size <= nums.length; size++) {
            int index = 0;
            List<Integer> set = new ArrayList<>();
            searchSet(result,set,size,index,nums);
        }
        return result;
    }
    private void searchSet(List<List<Integer>> result, List<Integer> workingSet, 
                            int targetSize, int startIndex, int[] arr) {
        if (workingSet.size() == targetSize) {
            result.add(new ArrayList<>(workingSet));
            return;
        }
        for (int i = startIndex; i < arr.length; i++) {
            workingSet.add(arr[i]);
            searchSet(result,workingSet,targetSize, i + 1,arr);
            workingSet.remove(workingSet.size() - 1);
        }
    }
}
