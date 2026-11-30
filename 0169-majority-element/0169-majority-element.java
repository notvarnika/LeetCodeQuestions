class Solution {
    public int majorityElement(int[] nums) {
        int n =0; int ret =0;
        for (int num : nums){
            if(n==0)ret = num;
            if(num!=ret) n--;
            else n++;
        }
        return ret;
    }
}