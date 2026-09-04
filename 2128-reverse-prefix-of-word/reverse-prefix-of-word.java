class Solution {
    private String match(String w,int index)
    {
        int i=0,j=index-1;
        char[] ch=w.toCharArray();
        while(i<j)
        {
            char temp=ch[j];
            ch[j]=ch[i];
            ch[i]=temp;
            i++;
            j--;
        }
        StringBuilder sb=new StringBuilder();
        for(int k=0;k<ch.length;k++)
        {
            sb.append(ch[k]);
        }
        return sb.toString();
    }
    public String reversePrefix(String word, char ch) {
        int l=word.length();
        int index=0;
        boolean found=false;
        String ans="";
        for(int i=0;i<l;i++)
        {
            if(word.charAt(i)== ch)
            {
                index=i+1;
                found=true;
                break;
            }
        }
        if(!found)
        {
            return word;
        }
        else
        {
            ans= match(word,index);
        }
        return ans;
    }
}