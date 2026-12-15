class Solution {
    public int reverseDegree(String s) {
        int n = s.length();
        int answer = 0;
        for(int i=0;i<n;i++){
            int indexValue = s.charAt(i) -'a';
            int reverse = 26 - indexValue;
            int postion  = i + 1;
            answer = answer + reverse * postion;
        }
        return answer;
    }
}