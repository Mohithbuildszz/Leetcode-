class Solution {
    public boolean isCovered(int[][] ranges, int left, int right) {
        int rows = ranges.length;
        int cols = ranges[0].length;
        boolean result = true;
        for(int i=left;i<=right;i++){
            boolean found = false;
            for(int j=0;j<rows;j++){
                if (ranges[j][0] <= i && i <= ranges[j][1]) {
                found = true;
                break;
        }
            }
            if(!found){
                result = false;
                break;
            }
        }
        return result;
    }
}