class Solution {
    public int largestAltitude(int[] gain) {
        int n  = gain.length;
        int count = 0;
        int max = 0;
        for(int i=0;i<n;i++){
           count = count+ gain[i];
            max = Math.max(max,count);
        }
        return max;
    }
}