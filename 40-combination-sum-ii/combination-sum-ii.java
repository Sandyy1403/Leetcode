class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> arr=new ArrayList<>();
        ArrayList<Integer> arr1=new ArrayList<>();
        int t=0;
        HashSet<List<Integer>> set=new HashSet<>();
        Arrays.sort(candidates);
        fun(t,candidates,target,arr,arr1,set);
        return arr;
    }
    public static void fun(int t,int[] candidates,int target,List<List<Integer>> arr,List<Integer> arr1,HashSet<List<Integer>> set)
    {
        if(t>=candidates.length)
        {  
            if(target==0&&(!set.contains(arr1)))
            {
                arr.add(new ArrayList(arr1));
                set.add(new ArrayList<>(arr1));
            }
            return ;
        }
        if(target>=candidates[t])
        {
            arr1.add(candidates[t]);
            fun(t+1,candidates,target-candidates[t],arr,arr1,set);
            arr1.remove(arr1.size()-1);
        }
        int n=t+1;
        while(n<candidates.length &&candidates[t]==candidates[n])
             n++;
        fun(n,candidates,target,arr,arr1,set);
    }
}