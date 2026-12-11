class Solution {
    public int maximumUniqueSubarray(int[] nums) {
        int n = nums.length;
        int maxCount = 0;
        int left = 0;
        int sum =0;
        HashSet <Integer> result =  new HashSet<>();
        for(int right = 0; right < n;right++){
            while(result.contains(nums[right])){
                sum -= nums[left];
                result.remove(nums[left]);
                left++;
            }
            result.add(nums[right]);
            sum += nums[right];
            maxCount = Math.max(maxCount, sum);
        }
        return maxCount;
    }
}