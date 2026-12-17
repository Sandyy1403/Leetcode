class Solution {
    public String kthDistinct(String[] arr, int k) {
        
        HashMap<String,Integer> str=new HashMap<>();
        int t=1;
        for(int i=0;i<arr.length;i++)
           str.put(arr[i],str.getOrDefault(arr[i],0)+1);
        for(int i=0;i<arr.length;i++)
        {
            if(str.get(arr[i])==1)
            {
                if(t==k)
                  return arr[i];
                t++;
            }
        }
        return "";
    }
}