class Solution {
    public int numTimesAllBlue(int[] nums) {
        int val=0;
        int max=0;
        int n=nums.length;
        for(int i=0;i<n;i++)
        {
         max=Math.max(max,nums[i]);
         if(max==i+1)
         {
            val++;
         }
        }
        return val;
    }
}