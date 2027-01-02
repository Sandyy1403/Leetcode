class Solution {
    public String removeDigit(String number, char digit) {
        int num=digit-'0';
        long max=0;
        String ans="";
        for(int i=0;i<number.length();i++)
        {  
            int ch=number.charAt(i)-'0';
            if(ch==num)
            {
                StringBuilder str=new StringBuilder(number);
                 str.deleteCharAt(i);
                 String str1=str.toString();
                if(ans.equals("")||ans.compareTo(str1)<0)
                 {    
                    ans=str1;
                 }
            }
        }
        return ans;
    }
}