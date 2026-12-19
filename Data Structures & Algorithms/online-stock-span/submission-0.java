class StockSpanner {

    Stack<int[]> stack;
    int currentPosition = 0;
    public StockSpanner() {
        stack = new Stack<int[]>();
    }
    
    public int next(int price) {
        int ans = 0;
        currentPosition++;
        while(!stack.isEmpty() && stack.peek()[0] <= price){
            stack.pop();
        }
        ans = currentPosition - (stack.isEmpty() ? 0 : stack.peek()[1]);
        stack.push(new int[]{price,currentPosition});
        return ans;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */