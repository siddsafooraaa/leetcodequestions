class Solution {
    public int findMirrorException(int[] nums) {
        for(int i=0;i<nums.length;i++){
            int result=reverse(nums[i]);
            boolean found =false;
            for(int j=0;j<nums.length;j++){
                if(result==nums[j]){
                    found=true;
                    break;
                }
                }
                 if(!found){
                    return nums[i];
            }
        }
        return -1;
    }
    public int reverse(int n){
        int ans=0;
        while(n>0){
            int rem=n%10;
            ans=ans*10+rem;
            n=n/10;
        }
        return ans;
    }
}