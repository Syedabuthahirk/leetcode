class Solution {
    public int minPartitions(String n) {
        int max=Integer.MIN_VALUE;
        for(char c:n.toCharArray())
        {
            int m=c-'0';
            max=Math.max(max,m);
        }
        return max;
    }
}