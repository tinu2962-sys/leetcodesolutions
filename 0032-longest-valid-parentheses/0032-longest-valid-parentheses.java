class Solution {
    public int longestValidParentheses(String s) {
       Stack<Integer> hs=new Stack<>();
       int best=0;
       hs.push(-1);
       for(int i=0;i<s.length();i++){
        char ch=s.charAt(i);
        if(ch=='('){
            hs.push(i);
        }else{
            hs.pop();
            if(hs.isEmpty()){
                hs.push(i);
            }else{
                best=Math.max(best,i-hs.peek());
            }
        }
       } 
       return best;
    }
}