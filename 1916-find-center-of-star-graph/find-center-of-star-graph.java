class Solution {
    public int findCenter(int[][] edges){
         ArrayList<ArrayList<Integer>> arr=new ArrayList<>();
         int n4=edges.length+1;
         for(int i=0;i<=n4;i++)
         {
            arr.add(new ArrayList<>());
         }
         for(int i=0;i<edges.length;i++)
         {
            int n=edges[i][0];
            int n1=edges[i][1];
            arr.get(n).add(n1);
            arr.get(n1).add(n);
         }
         Queue<Integer> q=new LinkedList<>();
         int[] vis=new int[n4+1];
         q.offer(1);
         vis[1]=1;
         while(!q.isEmpty())
         {
             int n2=q.poll();
             vis[n2]=1;
             if(arr.get(n2).size()==n4-1)
             return n2;
             for(int i:arr.get(n2))
             {
                if(vis[i]!=1)
                {
                    q.add(i);
                }
             }
         }
         return -1;
    }
}