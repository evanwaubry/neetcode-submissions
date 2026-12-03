class MinStack {

    private Stack<Integer> stack;     // the actual values
    private Stack<Integer> minStack;  // the min at each level

    public MinStack() {
        stack = new Stack<>();
        minStack = new Stack<>();
    }

    public void push(int val) {
        stack.push(val);                        // always store the value
        if (minStack.isEmpty()) {
            minStack.push(val);                 // first item: it's the min
        } else {
            minStack.push(Math.min(val, minStack.peek()));  // smaller of new value vs current min
        }
    }

    public void pop() {
        stack.pop();                            // remove from both,
        minStack.pop();                         // so they stay the same height
    }

    public int top() {
        return stack.peek();                    // top value, not removed
    }

    public int getMin() {
        return minStack.peek();                 // top of minStack = current min
    }
}