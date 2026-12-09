class Solution {
    public String mergeAlternately(String word1, String word2) {
        int n = word1.length();
        int m = word2.length();
        int left = 0;
        int right = 0;
        StringBuilder sb = new StringBuilder();
       while(left < n || right < m){
        if(left < n){
         sb.append(word1.charAt(left));
         left++;
        } if(right < m) {
            sb.append(word2.charAt(right));
                right++;
        }
       }
return sb.toString();
        }
}