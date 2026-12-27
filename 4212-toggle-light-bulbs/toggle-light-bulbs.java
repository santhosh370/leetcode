class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> list) {
        int[]arr=new int[101];
        for(int i=0;i<list.size();i++)
        {
            if(arr[list.get(i)]==0)
            {
                arr[list.get(i)]=1;
            }
            else
            {
                arr[list.get(i)]=0;
            }
        }
        List<Integer>list2=new ArrayList<>();
        for(int i=0;i<101;i++)
        {
            if(arr[i]==1)
            {
                list2.add(i);
            }
        }
        return list2;
    }
}