class Solution {
    public boolean checkIfPangram(String sentence) {
       sentence=sentence.toLowerCase();
       int[] seen=new int[26];
       for(char c:sentence.toCharArray())
       {
          seen[c-'a']++;
       }
       for(int count:seen)
       {
         if(count==0)
           return false;
       }
       return true;
    }
}