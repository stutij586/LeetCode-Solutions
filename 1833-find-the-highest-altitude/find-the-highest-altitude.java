class Solution {
    public int largestAltitude(int[] gain) {
        int max=0,curAlt;
        if(gain.length==0) return max;
        if(gain.length==1 && gain[0]>0) return gain[0];
        curAlt=gain[0];
        if(curAlt>max){
            max=curAlt;
        }
        for(int i=1;i<gain.length;i++){
            curAlt=gain[i]+curAlt;
            if(curAlt>max && curAlt>0){
                max=curAlt;
            }
        }
        return max;
    }
}