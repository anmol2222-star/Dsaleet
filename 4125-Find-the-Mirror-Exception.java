class Solution {
    public int findMirrorException(int[] nums) {
        HashSet<Integer>Set=new HashSet<>();
        for(int num:nums){
            if(!Set.contains(num)){
                Set.add(num);
            }
        }
        for(int num:nums){
            if(!Set.contains(reverse(num))){
                return num;
            }
        }
        return -1;
    }
    public int reverse(int num){
        int rev =0;
        while(num!=0){
            int digit=num%10;
            rev=rev*10+digit;
            num=num/10;
        }
        return rev;
    }
}