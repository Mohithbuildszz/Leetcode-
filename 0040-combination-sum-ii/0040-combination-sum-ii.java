class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> result = new ArrayList<>();
        Arrays.sort(candidates);
recursion(0, target, result, candidates, ans);
return ans;
    } 
    
    public void recursion(int index, int target,List<Integer> result, int[] candidates, List<List<Integer>> ans){
        if(target == 0){
            ans.add(new ArrayList<>(result));
            return;
        }
         if (target < 0 || index == candidates.length) return;
         result.add(candidates[index]);
         recursion(index + 1, target - candidates[index], result, candidates, ans);
         result.remove(result.size() - 1);
         for(int i = index + 1; i < candidates.length; i++) {
            if(candidates[i] != candidates[index]) {
                recursion(i, target, result, candidates, ans);
                break;
                     }
              }
        }
}