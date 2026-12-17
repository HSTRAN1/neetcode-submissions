class Solution {
    public List<String> letterCombinations(String digits) {
        Map<Integer, String> map = new HashMap<>();
        map.put(2, "abc");
        map.put(3,"def");
        map.put(4,"ghi");
        map.put(5,"jkl");
        map.put(6,"mno");
        map.put(7,"pqrs");
        map.put(8,"tuv");
        map.put(9,"wxyz");
        StringBuilder workString = new StringBuilder();
        List<String> result = new ArrayList<>();

        if (digits.isEmpty())
            return result;

        backtrack(digits, 0, map, result, workString);
        
        return result;

    }
    private void backtrack(String digits, int index, Map<Integer, String> map,
                        List<String> result, StringBuilder workString) {
        if (index == digits.length()) {
            result.add(workString.toString());
            return;
        }
        char arr[] = map.get(digits.charAt(index) - '0').toCharArray();
        for (char ch : arr) {
            workString.append(ch);

            backtrack(digits, index + 1, map, result, workString);

            workString.deleteCharAt(workString.length() -1);
        }
    }
}
