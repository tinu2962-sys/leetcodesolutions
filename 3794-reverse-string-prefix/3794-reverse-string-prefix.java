class Solution {
    public String reversePrefix(String s, int k) {
        String rev;
        if(k==1){
            return s;
        }
        int l=0;
        int r=k-1;
         char ch[]=s.toCharArray();
        while(l<r){
            char temp=ch[l];
            ch[l]=ch[r];
            ch[r]=temp;
            l++;
            r--;
        }
        return new String(ch);
    }
}