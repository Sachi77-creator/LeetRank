class Solution {
    public int calPoints(String[] operations) {
        int sum=0;
        Stack<Integer> stack=new Stack<>();
        for(String op:operations)
        {
            if(op.equals("C"))
            {
                stack.pop();
            }
            else if(op.equals("D"))
            {
                int score=stack.peek()*2;
                stack.push(score);
            }
            else if(op.equals("+"))
            {
                int top=stack.pop();
                int newScore=top+stack.peek();
                stack.push(top);
                stack.push(newScore);
            }
            else
            {
                stack.push(Integer.parseInt(op));
            }
        }
        for(int val:stack)
        {
            sum+=val;
        }
        return sum;
    }
}