class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character, Integer> first = new HashMap<>();
        Map<Character, Integer> second = new HashMap<>();   // fix: "Chracter" typo

        for (char c : s.toCharArray()) {
            first.put(c, first.getOrDefault(c, 0) + 1);    // fix: semicolon
        }

        for (char c : t.toCharArray()) {                   // fix: loop over t, and name it c
            second.put(c, second.getOrDefault(c, 0) + 1);  // fix: semicolon
        }

        return first.equals(second);
    }                                                      // fix: the method closes HERE
}