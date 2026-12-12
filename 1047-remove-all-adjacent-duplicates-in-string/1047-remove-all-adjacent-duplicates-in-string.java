class Solution {
    public String removeDuplicates(String s) {
       ArrayList<Character> ls=new ArrayList<>();
       for(int i=0;i<s.length();i++){
        char ch=s.charAt(i);
        if(!ls.isEmpty()&&ls.get(ls.size()-1)==ch){
            ls.remove(ls.size()-1);
        }else{
            ls.add(ch);
        }
       }
       StringBuilder ans=new StringBuilder();
       for(char c:ls){
        ans.append(c);
       }
       return ans.toString();
    }
}