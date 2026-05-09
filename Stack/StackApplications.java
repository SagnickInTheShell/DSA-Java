/**
 * Stack Applications - Practical use cases
 * Topics: Parentheses Matching, Expression Evaluation, Backtracking
 */
public class StackApplications {
    
    // Check if parentheses are balanced
    public static boolean isBalanced(String s) {
        java.util.Stack<Character> stack = new java.util.Stack<>();
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            } else if (c == ')' || c == '}' || c == ']') {
                if (stack.isEmpty()) return false;
                char top = stack.pop();
                if (!isMatching(top, c)) return false;
            }
        }
        return stack.isEmpty();
    }
    
    private static boolean isMatching(char open, char close) {
        return (open == '(' && close == ')') ||
               (open == '{' && close == '}') ||
               (open == '[' && close == ']');
    }
    
    // Reverse a string using stack
    public static String reverseString(String s) {
        java.util.Stack<Character> stack = new java.util.Stack<>();
        for (char c : s.toCharArray()) {
            stack.push(c);
        }
        StringBuilder result = new StringBuilder();
        while (!stack.isEmpty()) {
            result.append(stack.pop());
        }
        return result.toString();
    }
    
    public static void main(String[] args) {
        System.out.println("Balanced: " + isBalanced("({[]})"));
        System.out.println("Not Balanced: " + isBalanced("({[}])"));
        System.out.println("Reverse: " + reverseString("HELLO"));
    }
}
