class Solution {
    public int evalRPN(String[] tokens) {
        ArrayList<String> operators = new ArrayList(List.of("+","-","*","/"));
        Stack<Integer> stack = new Stack<>();
        int var1;
        int var2;
        for (String entry : tokens){
            if (operators.contains(entry)){
                switch (entry) {
                    case "+" : 
                        stack.push(stack.pop() + stack.pop());
                        break;
                    case "-" : 
                        var1 = stack.pop();
                        var2 = stack.pop();
                        stack.push(var2 - var1);
                        break;
                    case "/" : 
                        var1 = stack.pop();
                        var2 = stack.pop();
                        stack.push(var2 / var1);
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
