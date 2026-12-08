class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] answer=new int[nums.length];
        int[] lprod=new int[nums.length];
        int[] rprod=new int[nums.length];
        lprod[0]=1;
        for(int i=1;i<nums.length;i++){
            lprod[i]=lprod[i-1]*nums[i-1];
        }
        rprod[nums.length-1]=1;
        for(int i=nums.length-2;i>=0;i--){
            rprod[i]=rprod[i+1]*nums[i+1];
        }
        for(int i=0;i<nums.length;i++){
            answer[i]=lprod[i]*rprod[i];
        }
        return answer;
    }
}