class Solution {
    public boolean isValid(String s) {
       Stack<Character> hs=new Stack<>();
       char ch[]=s.toCharArray();
       for(int i=0;i<ch.length;i++){
            if(ch[i]=='('||ch[i]=='['||ch[i]=='{'){
                hs.push(ch[i]);
            }else{
                if(hs.isEmpty()) return false;
                char top=hs.pop();
                if((ch[i]==')'&&top!='(')||(ch[i]==']'&&top!='[')||(ch[i]=='}'&&top!='{')){
                    return false;
                }
            }
       }
       return hs.isEmpty();
    }
}