class Solution {
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        
        List<List<Integer>> arr=new ArrayList<>();
        ArrayList<Integer> arr1=new ArrayList<>(); 
        dfs(0,graph,arr,arr1);
        return arr;
    }
    public void dfs(int n,int[][] graph,List<List<Integer>> arr, ArrayList<Integer> arr1)
    {
        arr1.add(n);
        if(n==graph.length-1)
        {
            arr.add(new ArrayList<>(arr1));
            arr1.remove(arr1.size()-1);
            return ;
        }
        for(int i:graph[n])
        { 
            dfs(i,graph,arr,arr1);
        }
        arr1.remove(arr1.size()-1);
    }
}