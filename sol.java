class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        if(strs == null || strs.length == 0) return new ArrayList<>();
        Map <String, List<String>> map = new HashMap<>();
        for(String str : strs) {
            String freq = getfrequencystring(str);
            if(map.containsKey(freq)) {
                map.get(freq).add(str);

            } else {
                List<String> list = new ArrayList<>();
                list.add(str);
                map.put(freq, list);
            }
        }
        return new ArrayList<>(map.values());
    }
    private String getfrequencystring(String str) {
        int freq[] = new int[26];
        for(char c: str.toCharArray()) {
            freq[c-'a']++;
        }
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i<26; i++) {
            if(freq[i] > 0) {
                sb.append((char)('a' + i));
                sb.append(freq[i]);
            }
        }
        return sb.toString();
    }
}
