class Solution {
    public int[] arrayChange(int[] nums, int[][] op) {
        HashMap<Integer, Integer> map  = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int i=0;i<op.length;i++){
            int replace = op[i][0];
            int with = op[i][1];
            int pos=map.get(replace);
            nums[pos]=with;
            map.remove(replace);
            map.put(with,pos);
            

        }
        return nums ;
    }
}