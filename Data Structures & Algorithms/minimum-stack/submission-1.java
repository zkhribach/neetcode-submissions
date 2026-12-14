class MinStack {
    ArrayList<Integer> stack;
    MinStack min;
    public MinStack() {
        this.stack = new ArrayList<>();
        this.min = new MinStack(0);
    }
    public MinStack(int a) {
        this.stack = new ArrayList<>();
    }
    
    public void push(int val) {
        stack.add(val); //1
        if (!min.stack.isEmpty() && val <= min.stack.get(min.stack.size() - 1)){
            min.stack.add(val);
        } else if (min.stack.isEmpty()){
            min.stack.add(val);
        }
    }
    
    public void pop() {
        int removed = stack.remove(stack.size() - 1); //1
        if (!min.stack.isEmpty() && min.top() == removed){
            min.stack.remove(min.stack.size() - 1);
        }
    }
    
    public int top() {
        if (!stack.isEmpty()){
            return stack.get(stack.size() - 1); //1;
        }
        return 1234;
    }
    
    public int getMin() {
        if (!stack.isEmpty()){
            return min.top(); //1;
        }
        // return stack.get(0);
        // O(n)
        return 1234;
    }
}
