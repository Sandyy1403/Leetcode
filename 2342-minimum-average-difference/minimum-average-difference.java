class Solution {
    public int minimumAverageDifference(int[] nums) {
        
        long sum=0;
        for(int i=0;i<nums.length;i++)
        {
            sum +=nums[i];
        }
        long t=1;
        long t1=nums.length-1;
        long t2=0;
        long n1=1000000000;
        int x=0;
        for(int i=0;i<nums.length;i++)
        {
           t2+=nums[i];
           long b=t2/t;
           long b1=sum-t2;
           if(t1==0)
             b1=0;
           else
             b1=b1/t1;
           long n=Math.abs(b-b1);
           if(n1>n)
           {
               x=i;
               n1=n;
           }
           t++;
           t1--;
        }
        return x;
    }
}