class Solution {
    public int[] concatWithReverse(int[] nums) {
        
        int[] arr=new int[2*nums.length];
        int t=arr.length-1;
        int t1=0;
        for(int i=0;i<nums.length;i++)
        {
            arr[t1]=nums[i];
            arr[t]=nums[i];
            t1++;
            t--;
        }
        return arr;
    }
}