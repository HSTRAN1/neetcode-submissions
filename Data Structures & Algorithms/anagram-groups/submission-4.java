class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> map = new HashMap<>();
        for (String word: strs)
        {
            int[] counts = new int[26];
            char[] chars = word.toCharArray();
            for (char ch : chars)
            {
                counts[ch - 'a']++;
            }
            String key = Arrays.toString(counts);
            if (!map.containsKey(key))
            {
                List<String> list = new ArrayList<>();
                list.add(word);
                map.put(key, list);
            } else {
                map.get(key).add(word);
            }
        }
        return new ArrayList<>(map.values());
    }
}
