class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
       List<List<Integer>> result = new ArrayList<>();
       List<Integer> current =  new ArrayList<>();
      Arrays.sort(candidates);
      recursion(0,target, result,current,candidates);
      return result;
    } private void recursion(int index,int target,List<List<Integer>> result,List<Integer> current, int[] candidates){
        if(target == 0){
            result.add(new ArrayList<>(current));
            return;
        }
        if(target < 0 || index >= candidates.length){
            return;
        }
        current.add(candidates[index]);
        recursion(index + 1, target - candidates[index], result,current,candidates);
        current.remove(current.size() - 1);
        int nextIndex = upperBound(  candidates, index + 1, candidates[index]);
        recursion(nextIndex,  target, result, current , candidates );
    } private int upperBound(int[] candidates, int low, int value){
        int n = candidates.length;
        int high = n - 1;
        while(low <= high){
            int mid = low + (high - low) / 2;
            if(candidates[mid] <= value){
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return low; 
    }
}