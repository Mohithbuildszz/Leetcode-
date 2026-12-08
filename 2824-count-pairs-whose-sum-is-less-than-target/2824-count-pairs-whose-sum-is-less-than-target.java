class Solution {
    public int countPairs(List<Integer> nums, int target) {
        int n = nums.size();
        Collections.sort(nums);
        int low = 0;
        int high = n - 1;
        int count =0;
        while(low <= high){
           int sum = nums.get(low) + nums.get(high);
           if(sum < target){
            count += high - low;
                low++;
           } else {
            high--;
           }
        }
        return count;
    }
}