class Solution {
    public String restoreString(String s, int[] indices) {
        char[] c=s.toCharArray();
        char[] result=new char[indices.length];
        for(int i=0;i<indices.length;i++)
        {
            result[indices[i]]=c[i];
        }
        return new String(result);
    }
}