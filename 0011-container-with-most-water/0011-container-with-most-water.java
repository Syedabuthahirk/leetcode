class Solution {
    public int maxArea(int[] nums) {
        int left=0;
        int right=nums.length-1;
        int max=0;
        while(left<right)
        {
            int min=Math.min(nums[left],nums[right]);
            int quantity=min*(right-left);
            if(nums[left]<nums[right]) left++;
            else   right--;
            max=Math.max(quantity,max);
        }
        return max;
    }
}