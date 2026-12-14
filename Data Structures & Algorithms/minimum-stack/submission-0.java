class MinStack {
    ArrayList<Integer> stack;

    public MinStack() {
        this.stack = new ArrayList<>();
    }
    
    public void push(int val) {
        stack.add(val);
    }
    
    public void pop() {
        stack.remove(stack.size() - 1);
    }
    
    public int top() {
        return stack.get(stack.size() - 1);
    }
    
    public int getMin() {
        Integer min = Integer.MAX_VALUE;
        for (int i : stack){
            if (min > i){
                min = i;
            }
        }
        return min;
    }
}
