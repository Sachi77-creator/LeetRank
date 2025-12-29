class Solution {
    public String removeDuplicateLetters(String s) {
        int[] lastIndex=new int[26];
        for(int i=0;i<s.length();i++)
        {
            lastIndex[s.charAt(i)-'a']=i;
        }
        Stack<Integer> st=new Stack();
        boolean[] seen=new boolean[26];
        for(int i=0;i<s.length();i++)
        {
            int curr=s.charAt(i)-'a';
            if(seen[curr])continue;
            while(!st.isEmpty() && curr<st.peek() && i<lastIndex[st.peek()]){
                seen[st.pop()]=false;
            }
            st.push(curr);
            seen[curr]=true;
        }
        StringBuilder sb=new StringBuilder();
        while(!st.isEmpty())
        {
            sb.append((char)(st.pop()+'a'));
        }
        return sb.reverse().toString();
    }
}