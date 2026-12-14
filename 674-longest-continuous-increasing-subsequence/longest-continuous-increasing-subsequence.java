class Solution {
    public int findLengthOfLCIS(int[] nums) {
        
        int n=0;
        int c=0;
        for(int i=1;i<nums.length;i++)
        {
            if(nums[i]>nums[i-1])
            {
                c++;
            }
            else
            {
              n=Math.max(c,n);
              c=0;
            }
        }
        return Math.max(c,n)+1;
    }
}