class Solution {
    public int minimumBuckets(String hamsters) {
        int tt = 0;
    for (int i=0;i<hamsters.length();i++) {
        if (hamsters.charAt(i)=='H') {
            if(i+1<hamsters.length() && hamsters.charAt(i+1)=='.'){
                tt++;
                i+=2;
            }
            else if(i>0 && hamsters.charAt(i-1)=='.') {
                tt++;
            }
        else {
            return -1;
        }
    }
}

return tt;
    }
}