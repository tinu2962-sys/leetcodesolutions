class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> hs = new HashSet<>();
        for (int num : nums) {
            hs.add(num);
        }
        int maxl = 0;
        for (int x : hs) {
            if (hs.contains(x - 1)) {
                continue;
            }
            int l = 1;
            while (hs.contains(x + l)) {
                l++;
            }
            maxl = Math.max(maxl, l); 
        }
        return maxl;
    }
}