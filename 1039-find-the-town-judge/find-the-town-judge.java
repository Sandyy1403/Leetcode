class Solution {
    public int findJudge(int n, int[][] trust) {
        HashMap<Integer,ArrayList> arr=new HashMap<>();
        int[] arr1=new int[n+1];
        for(int i=0;i<trust.length;i++)
        {
            if(!arr.containsKey(trust[i][0]))
            {
                arr.put(trust[i][0],new ArrayList<>());
            }
            arr.get(trust[i][0]).add(trust[i][1]);
            arr1[trust[i][1]]++;
        }
        for(int i=1;i<=n;i++)
        {
            if(!arr.containsKey(i)||arr.get(i).isEmpty())
              if(arr1[i]==n-1)
             return i;
        }
        return -1;
    }
}