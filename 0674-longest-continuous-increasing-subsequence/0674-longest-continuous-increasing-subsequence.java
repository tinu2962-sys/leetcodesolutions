class Solution {
    public int findLengthOfLCIS(int[] nums) {
       int count=1;
       int maxlen=1;
       int n=nums.length;
       for(int i=0;i<nums.length-1;i++){
        if(nums[i]<nums[i+1]){
            count++;
        }else{
            count=1;
        }
        maxlen=Math.max(maxlen,count);
       } 
       return maxlen;
    }
}