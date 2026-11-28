class Solution {
    public int maxDepth(String s) {
        int n = s.length();
        Stack<Character> result = new Stack<>();
        int count = 0;
        for(int i=0;i<n;i++){
            if(s.charAt(i) == '('){
                result.push(s.charAt(i));
                count = Math.max(count,result.size());
            } else if(s.charAt(i) == ')'){
                if(!result.isEmpty()){
                    result.pop();
                }
            }
        }
        return count;
    }
}