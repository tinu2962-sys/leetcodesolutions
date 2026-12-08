class Solution {
    public int singleNonDuplicate(int[] nums) {
        int ans=0;
        HashMap<Integer,Integer> hs=new HashMap<>();
        for(int n:nums){
            hs.put(n,hs.getOrDefault(n,0)+1);
        }
        for (Map.Entry<Integer, Integer> entry : hs.entrySet()) {
            if (entry.getValue() == 1) {
                ans = entry.getKey();
                break; 
            }
        }
        return ans;
    }
}