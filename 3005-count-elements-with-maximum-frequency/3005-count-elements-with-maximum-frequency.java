class Solution {
    public int maxFrequencyElements(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int max=1;
        for(int num:nums)
        {
            int freq=map.getOrDefault(num,0)+1;
            map.put(num,freq);
            if(freq>max)
            {
                max=freq;
            }
            
        }
        System.out.print(max+" ");
        int count=0;
        for(int num:map.values())
        {
            System.out.print(num+" ");
            if(num>=max)
            count=count+num;      }
        return count;
    }
}