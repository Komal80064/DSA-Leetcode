class Solution {
    public boolean isValid(String s) {
        if(s.length() == 0) return false;
        Stack<Character> stack = new Stack<>();
        for(char ch : s.toCharArray()){
            if(ch == '(' || ch == '[' || ch == '{') stack.push(ch);
            else {
                if(!stack.isEmpty()){
                    char top = stack.pop();

                    if(ch == ')' && top != '(') return false;
                    else if (ch == ']' && top != '[') return false;
                    else if (ch == '}' && top != '{') return false;
                }
                else return false;
            }
        }
        return stack.size() > 0 ? false : true;
    }
}