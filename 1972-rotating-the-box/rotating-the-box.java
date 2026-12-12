class Solution {
    public char[][] rotateTheBox(char[][] box)
    {
        char[][] ch=new char[box[0].length][box.length];
        int n=box[0].length;
        int n1=0;
        for(int i=0;i<ch.length;i++)
        {
            Arrays.fill(ch[i],'.');
        }
        for(int i=box.length-1;i>=0;i--)
        {   
            int b=n-1;
            for(int j=box[i].length-1;j>=0;j--)
            {
               if(box[i][j]=='#')
               {
                  ch[b][n1]='#';
                  b--;
               }
               else if(box[i][j]=='*')
               {
                  ch[j][n1]='*';
                  b = j - 1;
               }
            }
            n1++;
        }
        return ch;
    }
}