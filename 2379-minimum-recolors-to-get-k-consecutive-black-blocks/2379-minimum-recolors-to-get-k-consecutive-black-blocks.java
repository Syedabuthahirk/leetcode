class Solution {
    public int minimumRecolors(String s, int k) {
        int l=0;
        int min=Integer.MAX_VALUE;
        int count=0;
        for(int r=0;r<s.length();r++)
        {
            if(s.charAt(r)=='W')
            {
                count++;
            }
            while((r-l+1)>k)
            {
                if(s.charAt(l)=='W')
                {
                    count--;
                }
                l++;
            }
            if(r-l+1==k)
            {
                min=Math.min(count,min);
                
            }
            
        }
        return min;
    }
}