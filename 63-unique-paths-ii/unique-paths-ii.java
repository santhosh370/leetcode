class Solution {
    public int uniquePathsWithObstacles(int[][]nums) {
        int n=nums.length;
        int m=nums[0].length;
        int[][]dp=new int[n][m];

        if(nums[0][0]==1) return 0;
        for(int i=0;i<n;i++)
        {
            if(nums[i][0]==1)
            {
                break;
            }
            dp[i][0]=1;
        }

        for(int j=0;j<m;j++)
        {
            if(nums[0][j]==1)
            {
                break;
            }
            dp[0][j]=1;
        }

        for(int i=1;i<n;i++)
        {
            for(int j=1;j<m;j++)
            {
                if(nums[i][j]==1)
                {
                    dp[i][j]=0;
                }
                else
                {
                    dp[i][j]=dp[i-1][j]+dp[i][j-1];
                }
            }
        }
        return dp[n-1][m-1];
    }
}

