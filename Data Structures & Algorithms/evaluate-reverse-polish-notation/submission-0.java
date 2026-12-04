class Solution {
    public int evalRPN(String[] tokens) {
        
        Stack <Integer> stack = new Stack<>();
        for(String t : tokens) {
            if(t.equals("+") || t.equals("-") || t.equals("*") || t.equals("/")) {               int val1Int = stack.pop();
                int val2Int = stack.pop();
                String op = t;
                if(op.equals("+")) {
                    stack.push(val2Int + val1Int);
                }

                else if(op.equals("-")) {
                    stack.push(val2Int - val1Int);
                }
                else if(op.equals("/")) {
                    stack.push(val2Int / val1Int);
                }
                else {
                    stack.push(val2Int * val1Int);
                }
              
            } 
            else {
                int tNum = Integer.parseInt(t);  
              stack.push(tNum);  
            }

        } 
        return stack.pop();
    }
}
