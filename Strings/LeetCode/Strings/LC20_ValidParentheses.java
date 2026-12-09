# LeetCode 20 – Valid Parentheses

**Difficulty:** Easy

## Problem Statement
Given a string `s` containing only the characters `'('`, `')'`, `'{'`, `'}'`, `'['` and `']'`, determine if the input string is valid.

An input string is valid if:
1. Open brackets must be closed by the same type of brackets.
2. Open brackets must be closed in the correct order.
3. Every closing bracket must have a corresponding opening bracket.

## Examples

**Example 1:**
- Input: `s = "()"`
- Output: `true`

**Example 2:**
- Input: `s = "()[]{}"`
- Output: `true`

**Example 3:**
- Input: `s = "(]"`
- Output: `false`

**Example 4:**
- Input: `s = "([])"`
- Output: `true`

**Example 5:**
- Input: `s = "([)]"`
- Output: `false`

## Pattern
**Stack (LIFO – Bracket Matching)**

## Method Used
**Optimized – Stack**

- Push every opening bracket into the Stack.
- For a closing bracket, first check whether the Stack is empty.
- Compare the closing bracket with the top element using `peek()`.
- If they match, remove the opening bracket using `pop()`.
- If they don't match, return `false`.
- Finally, check whether the Stack is empty.

## Java Solution

```java
import java.util.Stack;

class ValidParentheses {
    public boolean isValid(String s) {
        Stack<Character> st = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch == '(' || ch == '[' || ch == '{') {
                st.push(ch);
            }
            else if (ch == ')' || ch == ']' || ch == '}') {

                if (st.isEmpty()) {
                    return false;
                }

                char top = st.peek();

                if ((ch == ')' && top == '(') ||
                    (ch == ']' && top == '[') ||
                    (ch == '}' && top == '{')) {

                    st.pop();
                }
                else {
                    return false;
                }
            }
        }

        return st.isEmpty();
    }
}
```

## Time Complexity (TC)

**O(n)**

- `n` = length of the input string.
- We traverse the string once.
- Each character is pushed or popped at most once.
- Therefore, TC = **O(n)**.

## Space Complexity (SC)

**O(n)**

- In the worst case, all characters are opening brackets.
- The Stack may store all `n` characters.
- Therefore, SC = **O(n)**.

## Dry Run

**Input:** `s = "{[()]}"`

| Character | Operation | Stack |
|---|---|---|
| `{` | Push | `{` |
| `[` | Push | `{ [` |
| `(` | Push | `{ [ (` |
| `)` | Match and pop | `{ [` |
| `]` | Match and pop | `{` |
| `}` | Match and pop | Empty |

**Final Result:** `true`

All brackets are matched in the correct order, and the Stack is empty.

**Key Learning:** We use Stack because brackets must close in the reverse order in which they were opened (LIFO).