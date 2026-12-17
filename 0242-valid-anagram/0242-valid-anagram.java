class Solution {
    public boolean isAnagram(String s, String t) {
        int freq1[]=new int[26];
        int freq2[]=new int[26];
        for(int i=0;i<s.length();i++){
            char ascii=s.charAt(i);
            freq1[ascii-97]++;
        }
        for(int i=0;i<t.length();i++){
            char ascii=t.charAt(i);
            freq2[ascii-97]++;
        }
        return Arrays.equals(freq1,freq2);
    }
}