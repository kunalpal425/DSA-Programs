import java.util.Stack;

public class ParenthesisValidator {
    public static boolean isValidParentheses(String expression) {
        // Stack to store opening brackets
        Stack<Character> stack = new Stack<>();

        // Traverse each character in the expression
        for (char ch : expression.toCharArray()) {
            // Push opening brackets onto the stack
            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            }
            // Check for closing brackets
            else if (ch == ')' || ch == '}' || ch == ']') {
                // If stack is empty or top of stack doesn't match, it's invalid
                if (stack.isEmpty() || !isMatchingPair(stack.pop(), ch)) {
                    return false;
                }
            }
        }

        // If stack is empty, all parentheses are balanced
        return stack.isEmpty();
    }

    // Helper function to check if two brackets are matching pairs
    private static boolean isMatchingPair(char open, char close) {
        return (open == '(' && close == ')') ||
               (open == '{' && close == '}') ||
               (open == '[' && close == ']');
    }

    public static void main(String[] args) {
        // Example expressions to test
        String[] testExpressions = {
            "()",        // Valid
            "({[]})",    // Valid
            "({[)]}",    // Invalid
            "((()))",    // Valid
            "([)]",      // Invalid
            "{[()]}",    // Valid
            "(",         // Invalid
            ")"          // Invalid
        };

        // Check each expression and print the result
        for (String expression : testExpressions) {
            System.out.println("Expression: " + expression + " -> " +
                (isValidParentheses(expression) ? "Valid" : "Invalid"));
        }
    }
}
