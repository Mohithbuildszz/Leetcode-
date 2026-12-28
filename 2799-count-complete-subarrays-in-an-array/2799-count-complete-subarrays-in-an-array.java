class Solution {
    public int countCompleteSubarrays(int[] nums) {
        int n = nums.length;
        HashSet<Integer> total = new HashSet<>();
        for(int i=0;i<n;i++){
            total.add(nums[i]);
        }
        int totalSubArray = total.size();
          HashMap<Integer, Integer> map = new HashMap<>();
        int left = 0;
        int count = 0;
        for(int right = 0;right<n;right++){
          map.put(nums[right],map.getOrDefault(nums[right], 0) + 1);
          while (map.size() == totalSubArray){
            count += n-right;
            map.put(nums[left],map.get(nums[left]) - 1);
            if (map.get(nums[left]) == 0) {
                map.remove(nums[left]);
}
left++;
          }
        }
        return count;
    }
}