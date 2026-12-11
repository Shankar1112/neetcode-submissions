class Solution {
    public int characterReplacement(String s, int k) {
        int maxFreq = 0;

        int left = 0, right = 0;

        Map<Character, Integer> map = new HashMap<>();

        int longest = 0;
        while (right < s.length()) {
            char c = s.charAt(right);
            map.put(c, map.getOrDefault(c, 0) + 1);
            if (map.get(c) > maxFreq) {
                maxFreq = map.get(c);
            }
            while (right - left + 1 - maxFreq > k) {
                map.put(s.charAt(left), map.get(s.charAt(left)) -1 );
                left++;
            }
            longest = Math.max(longest, right - left + 1);
            right++;
        }
        return longest;
    }
}
