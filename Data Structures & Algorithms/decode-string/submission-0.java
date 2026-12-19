//orcl
public class Solution {
    
public String decodeString(String s) {
    Stack<String> stringStack = new Stack<>();
    Stack<Integer> numberStack = new Stack<>();
    String currString = "";
    int currentNumber = 0;
    for (char c : s.toCharArray()) {
        if (c == '[') {
            stringStack.push(currString);
            numberStack.push(currentNumber);
            currString = "";
            currentNumber = 0;
        } else if (c == ']') {
            int num = numberStack.pop();
            String prevString = stringStack.pop();
            currString = prevString + currString.repeat(num);
        } else if (Character.isDigit(c)) {
            currentNumber = currentNumber * 10 + (c - '0');
        } else {
            currString += c;
        }
    }
    return currString;
}
    public String decodeString2(String s) {
        Stack<Integer> intStack = new Stack<>();
        Stack<StringBuilder> strStack = new Stack<>();
        StringBuilder cur = new StringBuilder();
        int k = 0;
        for (char ch : s.toCharArray()) {
            if (Character.isDigit(ch)) {
                k = k * 10 + ch - '0';
            } else if ( ch == '[') {
                intStack.push(k);
                strStack.push(cur);
                cur = new StringBuilder();
                k = 0;
            } else if (ch == ']') {
                StringBuilder tmp = cur;
                cur = strStack.pop();
                for (k = intStack.pop(); k > 0; --k) cur.append(tmp);
            } else cur.append(ch);
        }
        return cur.toString();
        /*
        String res = "";
        Stack<Integer> countStack = new Stack<>();
        Stack<String> resStack = new Stack<>();
        int idx = 0;
        while (idx < s.length()) {
            if (Character.isDigit(s.charAt(idx))) {
                int count = 0;
                while (Character.isDigit(s.charAt(idx))) {
                    count = 10 * count + (s.charAt(idx) - '0');
                    idx++;
                }
                countStack.push(count);
            }
            else if (s.charAt(idx) == '[') {
                resStack.push(res);
                res = "";
                idx++;
            }
            else if (s.charAt(idx) == ']') {
                StringBuilder temp = new StringBuilder (resStack.pop());
                int repeatTimes = countStack.pop();
                for (int i = 0; i < repeatTimes; i++) {
                    temp.append(res);
                }
                res = temp.toString();
                idx++;
            }
            else {
                res += s.charAt(idx++);
            }
        }
        return res;
        */
    }
}