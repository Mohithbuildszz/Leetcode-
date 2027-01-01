class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> beforeresult = new ArrayList<>();
        subsetBacktrack(0,nums,result,beforeresult);
        return result;
    } private  void subsetBacktrack(int index, int[] nums, List<List<Integer>> result, List<Integer> beforeresult){
        int n = nums.length;
        if(n == index){
            result.add(new ArrayList<>(beforeresult));
            return;
        }
        beforeresult.add(nums[index]);
        subsetBacktrack(index+1,nums,result,beforeresult);
        beforeresult.remove(beforeresult.size() - 1);
         subsetBacktrack(index+1,nums,result,beforeresult);
    }
}