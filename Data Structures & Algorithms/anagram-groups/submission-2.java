class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        Map<String, List<String>> result = new HashMap<>();

        for (String str : strs) {
            String key = getSignature(str);

            if (!result.containsKey(key)) {
                result.put(key, new ArrayList<String>());
            }
            result.get(key).add(str);
        }

        return new ArrayList<List<String>>(result.values());
    }

    public String getSignature(String s) {
        int[] count = new int[26];

        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
        }

        StringBuilder sb = new StringBuilder();
        for (int val : count) {
            sb.append(val).append('#');
        }

        return sb.toString();
    }
}