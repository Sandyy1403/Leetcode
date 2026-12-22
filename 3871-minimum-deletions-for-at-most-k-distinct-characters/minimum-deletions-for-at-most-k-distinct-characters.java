class Solution {
    public int minDeletion(String s, int k) {
        int[] freq=new int[26];
        int t=0;
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            if(freq[ch-'a']==0)
            {
                freq[ch-'a']++;
                t++;
            }
            else
            {
                freq[ch-'a']++;
            }
        }
        if(t<=k)return 0;
        Arrays.sort(freq);
        int sum=0;
        for(int i=0;i<freq.length;i++)
        {
            if(freq[i]==0)
            {
                continue;
            }
            else
            {
                sum+=freq[i];
                t--;
            }
            if(k==t)
              break;
        }
        return sum;
    }
}