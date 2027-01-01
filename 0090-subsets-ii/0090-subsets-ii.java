class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> ans = new ArrayList<>();
        Arrays.sort(nums);
            chikoo(0,ans,result,nums);
            return result;
    } private void chikoo(int index,List<Integer> ans, List<List<Integer>> result,int[] nums){
        int n = nums.length;
        if(index == n){
            result.add(new ArrayList<>(ans));
            return;
        }
        ans.add(nums[index]);
        chikoo(index+1,ans,result, nums);
        ans.remove(ans.size() - 1);

        int nextindex = upperbound(nums, index+1, nums[index]);
chikoo(nextindex, ans,result, nums );
    } private int upperbound(int[] nums,int low,int val){
        int  n = nums.length;
        low = 0;
        int high = n - 1;
        while(low <= high){
            int mid = low + (high - low);
            if(nums[mid] <= val){
                low = mid+1;
            } else {
                high = mid - 1;
            }
        }
        return low;
    }
}