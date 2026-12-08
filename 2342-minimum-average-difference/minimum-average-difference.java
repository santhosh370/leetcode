class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;

        long sum=0;
        for(int i=0;i<n;i++)
        {
            sum+=nums[i];
        }
        long left=0;
        long min=Long.MAX_VALUE;
        int ans=0;
        for(int i=0;i<n;i++)
        {
            left+=nums[i];

            long left_avg=left/(i+1);

            long right=0;

            if(i!=n-1)
            {
                right=(sum-left)/(n-i-1);
            }
            long diff=Math.abs(left_avg-right);

            if(diff<min)
            {
                min=diff;
                ans=i;
            }
        }
        return ans;
    }
}