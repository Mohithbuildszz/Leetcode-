class Solution {
    public int beautySum(String s) {
       int n = s.length();
       int beauty = 0;
       for(int i=0;i<n;i++){
       int[] freq = new int[26];
        for(int j=i;j<n;j++){
        int index = s.charAt(j) - 'a';
        freq[index]++;      
       int maxFreq = 0;
       int minFreq = Integer.MAX_VALUE;
          for(int k = 0; k < 26; k++) {
    if(freq[k] > 0) {
        maxFreq = Math.max(maxFreq, freq[k]);
        minFreq = Math.min(minFreq, freq[k]);
    }
}
 beauty += maxFreq - minFreq;
}
        }
        return beauty;
       }
    }