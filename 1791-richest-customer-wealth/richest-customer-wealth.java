class Solution {
    public int maximumWealth(int[][] accounts) {
        int max=0,sum=0;
        int m=accounts.length;
        int n=accounts[0].length;
        for(int i=0;i<m;i++){
            sum=0;
            for(int j=0;j<n;j++){
                sum=sum+accounts[i][j];
                if(sum>max){
                    max=sum;
                }
                else if(max>sum){
                    max=max;
                }
                else{
                    max=sum;
                }
            }
        }
        return max;
    }
}