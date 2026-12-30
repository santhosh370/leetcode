class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String,Integer>map=new HashMap<>();

        for(String s1:arr)
        
            map.put(s1,map.getOrDefault(s1,0)+1);
        
        for(String s1:arr)
        {
            if(map.get(s1)==1)
            {
                k--;

                if(k==0) return s1;
            }
        }
        return "";
    }
}
