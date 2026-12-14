class Solution {
    public boolean isValid(String s) {
        int n=s.length();
        if(n%2!=0) return false;
        Deque<Character> stack=new ArrayDeque<>();
        for(int i=0;i<n;i++){
            if(s.charAt(i)=='{' || s.charAt(i)=='[' || s.charAt(i)=='('){
                stack.push(s.charAt(i));
            }
            else if(s.charAt(i)==']'){
                if(stack.size()!=0 && stack.pop()=='[') continue;
                else return false;
                }
            else if(s.charAt(i)=='}'){
                if(stack.size()!=0 && stack.pop()=='{') continue;
                else return false;
                }
            else if(stack.size()!=0 ||s.charAt(i)==')'){
                if(stack.size()!=0 && stack.pop()=='(') continue;
                else return false;
                }               
    }
    return stack.isEmpty();
    }
}
