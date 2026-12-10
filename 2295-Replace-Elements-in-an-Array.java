class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int operation[]:operations){
            int oldval=operation[0];
            int newval=operation[1];
        
        int indx=map.get(oldval);
        nums[indx]=newval;

        map.remove(oldval);
        map.put(newval,indx);
        }
        return nums;

    }
}