class Solution {
    public List<String> generateParenthesis(int n) {
        ArrayList<String> result = new ArrayList<>();
        Cheack(n,0,0,"",result); //Intial stage of Recursive tree 
        return result;    // return final result;
    }

// helper function which constructs the recursive tree 
 private void Cheack(int n,int open,int close,String current, List<String> result){  

if(open > n) {
    return;   // base case 
}

//actully open bracket & closebracket have to bee equal and openbracket + closebracket is qual to 2 * n;
        if(open + close == 2 * n && open == close){  
            result.add(current);
            return;
        }  

// open pannaura bracket add on pannurom list la '('
        if(open < n){
            Cheack(n,open+1, close,current + '(',result);
        }
 //close pannaura bracket add on pannurom list la ')'
        if(close < open){
             Cheack(n,open, close+1,current + ')',result);
        }

    }
}