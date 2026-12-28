class Solution {
    public int countCompleteSubarrays(int[] nums) {
        int n = nums.length;
        HashSet<Integer> total = new HashSet<>();
        for(int i=0;i<n;i++){
            total.add(nums[i]);
        }
        int totalDisinct = total.size();
        int count = 0;
        for(int i=0;i<n;i++){
        HashSet<Integer> SubArray = new HashSet<>();
            for(int j=i;j<n;j++){
                SubArray.add(nums[j]);
                int Subarray = SubArray.size();
                if(totalDisinct == Subarray){
                    count++;
                }
            }
        }
        return count;
    }
}