class Solution {
    public long findPermutationDifference(String s, String t) {
        //  int[] freq=new int[26];
        //  int[] freq1=new int[26];
         ArrayList<ArrayList<Integer>> list=new ArrayList<>();
         ArrayList<ArrayList<Integer>> list1=new ArrayList<>();
         for(int i=0;i<26;i++)
         {
            list.add(new ArrayList<>());
            list1.add(new ArrayList<>());
         }
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            int in=ch-'a';
             list.get(in).add(i);
        }
        for(int i=0;i<t.length();i++)
        {
            char ch=t.charAt(i);
            int in=ch-'a';
            list1.get(in).add(i);
        }
        long max=0;
        for(int i=0;i<26;i++)
        {
             if(list.get(i).size()>0)
             {
                for(int j=0;j<list.get(i).size();j++)
                {
                    max +=(long)Math.abs(list.get(i).get(j)-list1.get(i).get(j));
                }
             }
        }
        return max;
    }
}