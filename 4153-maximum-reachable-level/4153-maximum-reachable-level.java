class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
      int p = x;
      int time = 0;
       while (p < 100) {
        int rate;
        if(p < 70){
             rate = fastRate;
        }else {
    rate = slowRate;
    }
      if (time + rate > t) {
                break;
            }
            time += rate;
            p++;
}
    return p;
    }
}