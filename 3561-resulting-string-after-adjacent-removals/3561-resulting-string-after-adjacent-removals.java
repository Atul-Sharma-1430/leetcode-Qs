class Solution {
    public String resultingString(String s) {
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < s.length(); i++) {

            if (!stack.isEmpty()) {
                char top = stack.peek();

                if (Math.abs((int) s.charAt(i) - (int) top) == 1 || Math.abs((int) s.charAt(i) - (int) top) == 25) {
                    stack.pop();
                } else {
                    stack.push(s.charAt(i));
                }
            } else {
                stack.push(s.charAt(i));
            }
        }

        StringBuilder ans = new StringBuilder();

        while (!stack.isEmpty()) {
            ans.append(stack.pop());
        }

        return ans.reverse().toString();
    }
}