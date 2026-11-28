class Solution {
    public int maxLength(int[] nums) {
        int ans=0;
        for(int i=0;i<nums.length;i++){
            int p=1;
            int g=nums[i];
            int l=nums[i];
            for(int j=i;j<nums.length;j++){
                p=p*nums[j];
                g=gcd(g,nums[j]);
                l=lcm(l,nums[j]);

                if (p==g*l) {
                    ans = Math.max(ans,j-i+1);
            }
        }
        }
        return ans;
    }
            public int gcd(int a,int b){
            while(b!=0){
            int temp=b;
            b=a%b;
            a=temp;
            }
            return a;
        }
        public int lcm(int a,int b){
            return (a/gcd(a,b))*b;
        }
    
}
