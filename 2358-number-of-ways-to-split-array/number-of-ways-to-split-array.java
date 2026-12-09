class Solution {
    public int waysToSplitArray(int[] nums) {
        
        long sum=0;
        for(int i=0;i<nums.length;i++)
        {
            sum +=nums[i];
        }
        long t=0;
        int n=0;
        for(int i=0;i<nums.length-1;i++)
        {
            t +=nums[i];
            long b=sum-t;
            if(t>=b)
               n++;
        }
        return n;
    }
}