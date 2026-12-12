class Solution {
    public long maxProduct(int[] nums) {
        int t=0;
        for(int i=0;i<nums.length;i++)
        {
            nums[i]=Math.abs(nums[i]);
        }
        int n=nums.length;
        Arrays.sort(nums);
        for(int i=n-1;i>=n-3;i--)
        {
            if(nums[i]==0)
              t++;
        }
        return t>1?0:(long)nums[n-1]*(long)nums[n-2]*100000;
    }
}