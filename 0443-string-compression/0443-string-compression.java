class Solution {
    public int compress(char[] chars) {
        int r=0;
        int w=0;
        while(r<chars.length){
            int count=0;
            char cc=chars[r];
            while(r<chars.length&&chars[r]==cc){
                count++;
                r++;
            }
            chars[w++]=cc;
            if(count>1){
                for(char c:String.valueOf(count).toCharArray()){
                    chars[w++]=c;
                }
            }
        }
        return w;
    }
}