class Solution {
    public int maximumCount(int[] nums) {
        int pc=0;
        int nc=0;
        int tc=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>0){
                pc++;
            }
            if(nums[i]<0){
                nc++;
            }
        }
        if(pc>nc){
            tc=pc;
        }else{
            tc=nc;
        }
        return tc;
    }
}