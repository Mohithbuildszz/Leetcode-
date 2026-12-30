class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> result = new ArrayList<>();
        Arrays.sort(candidates);
        recursion(0, target, result, candidates, ans);
        return ans;
    }

    public void recursion(int index, int target, List<Integer> result, int[] candidates, List<List<Integer>> ans) {
        if (target == 0) {
            ans.add(new ArrayList<>(result));
            return;
        }
        if (target < 0 || index == candidates.length) {
            return;
        }

        // 1. Pick the current element
        result.add(candidates[index]);
        recursion(index + 1, target - candidates[index], result, candidates, ans);
        result.remove(result.size() - 1);

        // 2. Not-pick: jump directly to the next distinct element using upperBound
        int nextIndex = upperBound(candidates, index + 1, candidates[index]);
        recursion(nextIndex, target, result, candidates, ans);
    }

    // Finds the first index >= low where candidates[index] > targetVal
    private int upperBound(int[] candidates, int low, int targetVal) {
        int high = candidates.length;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (candidates[mid] <= targetVal) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return low;
    }
}
