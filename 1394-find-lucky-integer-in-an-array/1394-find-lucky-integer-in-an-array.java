class Solution {
    public int findLucky(int[] arr) {
        HashMap<Integer,Integer> hm=new HashMap<>();
        int max=-1;
        for(int i=0;i<arr.length;i++){
            int k=arr[i];
            hm.put(k,hm.getOrDefault(k,0)+1);
        }
        for(int key:hm.keySet()){
            if(key==hm.get(key)){
                max=Math.max(max,key);
            }
        }
        return max;
    }
}