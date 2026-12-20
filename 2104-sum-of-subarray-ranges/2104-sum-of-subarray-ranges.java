class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long totalans = 0;
        for(int i=0;i<n;i++){
            int maxi = Integer.MIN_VALUE;
            int mini = Integer.MAX_VALUE;
            for(int j=i;j<n;j++){
                 maxi = Math.max(nums[j],maxi);
                 mini = Math.min(nums[j],mini);
                 totalans += maxi - mini;
            }
        }
        return (long) totalans;
    }
}