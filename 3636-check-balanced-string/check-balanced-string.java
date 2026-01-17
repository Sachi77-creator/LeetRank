class Solution {
    public boolean isBalanced(String num) {
        int oddsum=0,evensum=0;
        for(int i=0;i<num.length();i++)
        {
            if(i%2!=0)
            {
                oddsum+=Integer.parseInt(String.valueOf(num.charAt(i)));
            }
            else
            {
                evensum+=Integer.parseInt(String.valueOf(num.charAt(i)));
            }
        }
        if(oddsum==evensum)
          return true;
        else
          return false;
    }
}