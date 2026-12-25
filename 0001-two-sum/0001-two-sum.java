class Solution {
    public int[] twoSum(int[] nums, int target) {
        
    //    int n=nums.length;
    //     for(int i=0;i<n;i++)
    //     {
    //         for(int j=i+1;j<n;j++)
    //         {
    //             if(target==nums[i]+nums[j])
    //             {
    //                 return new int[]{i,j};
    //             }
    //         }
    //     }
    //     return new int[]{};

    HashMap<Integer,Integer> map=new HashMap<>();
    for(int i=0;i<nums.length;i++)
    {
        int num=nums[i];
        int needed=target-num;
        if(map.containsKey(needed))
        {
            return new int[]{map.get(needed),i};
        }

        map.put(num,i);
    }
    return new int[]{};
    } 
}