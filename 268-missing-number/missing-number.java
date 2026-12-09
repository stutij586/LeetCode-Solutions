class Solution {
    public int missingNumber(int[] nums) {
        Arrays.sort(nums);
        int n=nums.length;
        int miss=0;
        for(int i=0;i<n;i++){
            if(i!=nums[i]){
                miss=i;
                break;
            }
            else if(miss==0){
                miss=n;
            }
        }
        return miss;
    }
}