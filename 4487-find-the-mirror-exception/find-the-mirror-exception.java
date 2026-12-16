class Solution {
    public int findMirrorException(int[] nums) {
        int n=nums.length;
        for(int i=0;i<n;i++)
        {
            int num=nums[i];
            int temp=num;
            int rev=0;
            boolean a=false;
            while(num>0)
            {
                int digit=num%10;
                rev=rev*10+digit;
                num/=10;

            }
                for(int j=0;j<n;j++)
                {
                    if(nums[j]==rev)
                    {
                        a=true;
                        break;
                    }
                }
                if(a==false)
                {
                    return temp;
                }
            }
            
        return -1;
        }
        
    }
