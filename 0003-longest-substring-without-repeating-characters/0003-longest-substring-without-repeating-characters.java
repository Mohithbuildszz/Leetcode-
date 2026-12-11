class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        HashSet<Character> result = new HashSet<>();
        int left = 0;
        int maxlen =0;
        for(int right = 0; right < n; right++){
            while(result.contains(s.charAt(right))){
                result.remove(s.charAt(left));
                    left++;
                }
                result.add(s.charAt(right));
                int length = right - left + 1;
                maxlen = Math.max(maxlen, length);
            }
        return maxlen;
    }
}