class Solution {
    public int calPoints(String[] operations) {
        Deque<String> stack = new ArrayDeque<>();
        for (String op : operations) {
            if (op.equals("+")) {
                String tmp1 = stack.pop();
                String tmp2 = stack.pop();
                int sum = Integer.parseInt(tmp1) + Integer.parseInt(tmp2);
                stack.push(tmp2);
                stack.push(tmp1);
                stack.push(Integer.toString(sum));
            } else if (op.equals("C")) {
                stack.pop();
            } else if (op.equals("D")) {
                int tmp = Integer.parseInt(stack.peek()) * 2;
                stack.push(Integer.toString(tmp));
            } else {
                stack.push(op);
            }
        }
        return stack.stream()
               .mapToInt(Integer::parseInt)
               .sum(); 
    }
}