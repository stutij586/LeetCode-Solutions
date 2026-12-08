class Solution {
    public int pivotIndex(int[] nums) {
        int pivot=-1,lsum=0,rsum=0,sum=0;
        for(int i=0;i<nums.length;i++){
            sum=sum+nums[i];
        }
        for(int i=0;i<nums.length;i++){    
            rsum=sum-lsum-nums[i];
            if(lsum==rsum){
                pivot=i;
                break;
            }   
            lsum=lsum+nums[i]; 
        }    
        return pivot;
    }
}