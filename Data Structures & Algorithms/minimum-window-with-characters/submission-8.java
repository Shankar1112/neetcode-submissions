class Solution {
    public String minWindow(String s, String t) {
        Map<Character, Integer> tMap = new HashMap<>();

        for (char c : t.toCharArray()) {
            tMap.put(c, tMap.getOrDefault(c, 0) + 1);
        }

        int left = 0, right = 0;
        int minLen = Integer.MAX_VALUE;
        int[] res = new int[2];

        Map<Character, Integer> windowMap = new HashMap<>();
        int matches = 0;
        while (right < s.length()) {

            char c = s.charAt(right);

            if (!tMap.containsKey(c)) {
                right++;
                continue;
            }
            windowMap.put(c, windowMap.getOrDefault(c, 0) + 1);

            if (windowMap.get(c).equals(tMap.get(c))) {
                matches++;
            }

            while (left <= right && matches == tMap.size()) {

                if (right - left + 1 < minLen) {
                    minLen = right - left + 1;
                    res[0] = left;
                    res[1] = right;
                }
                char d = s.charAt(left);
                if (!tMap.containsKey(d)) {
                    left++;
                    continue;
                }
                windowMap.put(d, windowMap.get(d) - 1);

                if (tMap.get(d) > windowMap.get(d)) {
                    matches--;
                }
                left++;
            }
            right++;
        }
        return minLen != Integer.MAX_VALUE ? s.substring(res[0], res[1] + 1) : "";
    }
}
