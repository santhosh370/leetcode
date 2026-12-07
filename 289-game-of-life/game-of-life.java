class Solution {
    public void gameOfLife(int[][] nums) {
        int n=nums.length;
        int m=nums[0].length;

        int[]dx={-1,-1,-1,0,0,1,1,1};
        int[]dy={-1,0,1,-1,1,-1,0,1};

        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
                int live=0;
                for(int k=0;k<8;k++)
                {
                    int x=i+dx[k];
                    int y=j+dy[k];

                    if(x>=0 && x<n && y>=0 && y<m)
                    {
                        if(nums[x][y]==1 || nums[x][y]==2)
                        {
                            live++;
                        }
                    }
                }
                if(nums[i][j]==1)
                {
                    if(live<2 || live>3)
                    {
                        nums[i][j]=2;
                    }

                }
                else
                {
                    if(live==3)
                    {
                        nums[i][j]=3;
                    }
                }
            }
        }
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
                if(nums[i][j]==2)
                {
                    nums[i][j]=0;
                }
                else if(nums[i][j]==3)
                {
                    nums[i][j]=1;
                }
            }
        }
    }
}