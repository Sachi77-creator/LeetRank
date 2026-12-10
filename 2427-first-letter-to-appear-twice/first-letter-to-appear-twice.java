class Solution {
    public char repeatedCharacter(String s) {
       boolean[] visited=new boolean[26];
       for(int i=0;i<s.length();i++)
       {
           char c=s.charAt(i);
           if(visited[c-'a'])
           {
              return c;
           }
           visited[c-'a']=true;
       }
       return ' ';
    }
}