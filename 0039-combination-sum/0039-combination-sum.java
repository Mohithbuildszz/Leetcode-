class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        backtrack(0, current, target, candidates, result);
        return result;
    }
    private void backtrack(int index, List<Integer> current, int target,int[] arr, List<List<Integer>> result) {
        // Base case: target reached
        if (target == 0) {
            result.add(new ArrayList<>(current));
            return;
        }
        // No more elements
        if (index == arr.length) {
            return;
        }
        // Take current element (only if it doesn't exceed target)
        if (arr[index] <= target) {
            current.add(arr[index]);
            backtrack(index, current, target - arr[index], arr, result);
            // Backtrack: remove the selected element
            current.remove(current.size() - 1);
        }
        // Skip current element
        backtrack(index + 1, current, target, arr, result);
    }
}