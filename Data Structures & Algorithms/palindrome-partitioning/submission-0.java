class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> result = new ArrayList<>();
        List<String> workList = new ArrayList<>();
        backtrack(s, 0, result, workList);

        return result;
    }
    private void backtrack(String s, int startIndex, 
                        List<List<String>> result, List<String> workList) {
        if (startIndex == s.length()) {
            result.add(new ArrayList<>(workList));
            return;
        }

        for (int i = startIndex; i < s.length(); i++) {
            String sub = s.substring(startIndex, i + 1);

            if (!isPalindrome(sub))
                continue;

            workList.add(sub);

            backtrack(s, i + 1, result, workList);

            workList.remove(workList.size() - 1);
                
        }
    }
    private boolean isPalindrome(String sub) {
        int start = 0;
        int end = sub.length() - 1;
        while (start < end) {
            if (sub.charAt(start) != sub.charAt(end))
                return false;
            start++;
            end--;
        }
        return true;
    }
    
}
