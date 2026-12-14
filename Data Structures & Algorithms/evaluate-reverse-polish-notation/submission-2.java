class Solution {
    public int evalRPN(String[] tokens) {
        ArrayList<String> operators = new ArrayList(List.of("+","-","*","/"));
        Stack<Integer> stack = new Stack<>();
        
        for (String entry : tokens){
            if (operators.contains(entry)){
                switch (entry) {
                    case "+" : 
                        stack.push(stack.pop() + stack.pop());
                        break;
                    case "-" : 
                        int var1 = stack.pop();
                        int var2 = stack.pop();
                        stack.push(var2 - var1);
                        break;
                    case "/" : 
                        int var3 = stack.pop();
                        int var4 = stack.pop();
                        stack.push(var4 / var3);
                        break;                    
                    case "*" : 
                        stack.push(stack.pop() * stack.pop());
                        break;
                }
            } else{
                stack.push(Integer.parseInt(entry));
            }
            
        }
        return stack.pop();
    }
}
