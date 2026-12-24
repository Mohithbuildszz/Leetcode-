class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        ArrayList<Integer> current = new ArrayList<>();
        backtrack(0,current,ans,nums,nums.length);
        return ans;
    } 
    
private void backtrack(int index,List<Integer> current,List<List<Integer>> ans,int[] nums,int n){
if(index == n){
   ans.add(new ArrayList<>(current));
   return;
}

current.add(nums[index]);
backtrack(index+1,current,ans,nums,n);

current.remove(current.size() - 1);
backtrack(index+1,current,ans,nums,n);
    }
}