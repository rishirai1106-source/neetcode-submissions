class Solution {
    public int evalRPN(String[] tokens) {
    Stack<Integer> stack = new Stack<>();
    for (String token : tokens) {
     if (token.equals("+")) {
    int b = stack.pop();
    int a = stack.pop();
    int c = a + b;
    stack.push(c);
}
    else if (token.equals("-")) {
    int b = stack.pop();
    int a = stack.pop();
    int c = a - b;
    stack.push(c);
}

    else if (token.equals("*")) {
    int b = stack.pop();
    int a = stack.pop();
    int c = a * b;
    stack.push(c);
}
    else if (token.equals("/")) {
    int b = stack.pop();
    int a = stack.pop();
    int c = a / b;
    stack.push(c);
}
 else {
    stack.push(Integer.parseInt(token));
}
   }
   return stack.peek();

   }
}
