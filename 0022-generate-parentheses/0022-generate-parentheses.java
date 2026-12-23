class Solution {
    public List<String> generateParenthesis(int n) {
        ArrayList<String> result = new ArrayList<>();
        Cheack(n,0,0,"",result);
        return result;
    } private void Cheack(int n,int open,int close,String current, List<String> result){
      
        if(open + close == 2 * n && open == close){
            result.add(current);
            return;
        }
        if(open < n){
            Cheack(n,open+1, close, current + '(', result);
        }
        if(close < open){
             Cheack(n,open, close+1, current + ')', result);
        }
    }
}