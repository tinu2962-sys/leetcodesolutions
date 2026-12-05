class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> hm=new ArrayList<>();
        hm.add(1);
        ans.add(hm);
        for(int i=1;i<=rowIndex;i++){
            List<Integer> hr=new ArrayList<>();
            hr.add(1);
            for(int j=1;j<i;j++){
                int val=ans.get(i-1).get(j)+ans.get(i-1).get(j-1);
                hr.add(val);
            }
            hr.add(1);
            ans.add(hr);
        }
        return ans.get(rowIndex);
    }
}