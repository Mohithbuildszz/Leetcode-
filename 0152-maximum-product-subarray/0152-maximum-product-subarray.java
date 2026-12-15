class Solution {
    public int maxProduct(int[] nums) {
        int n = nums.length;
        int answer = Integer.MIN_VALUE;
        int prefix = 1;
        int suffix = 1;
        for(int i=0;i<n;i++){
            if(prefix == 0) prefix = 1;
            if(suffix == 0) suffix = 1;
            prefix *= nums[i];
            suffix *= nums[n-i-1];
            int res = Math.max(prefix,suffix);
            answer = Math.max(answer,res);
        }
        return answer ;
    } 
}