class Solution {
    public int findMirrorException(int[] nums) {
        
        ArrayList<Integer> arr=new ArrayList<>();
        for(int i=0;i<nums.length;i++)
        {   
            if(!arr.contains(nums[i]))
              arr.add(nums[i]);
        }
       // System.out.println(arr);
        for(int i=0;i<arr.size();i++)
        {
            int b=arr.get(i);
            int t1=0;
            while(b>0)
            {
               int t=b%10;
               t1=(t1*10)+t;
               b/=10;
            }
            //System.out.println(t1);
            if(!arr.contains(t1))
               return arr.get(i);
        }
        return -1;
    }
}