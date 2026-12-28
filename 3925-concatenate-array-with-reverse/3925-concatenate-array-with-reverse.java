class Solution {
    public int[] concatWithReverse(int[] nums) {
        int len=nums.length*2;
        int[] rez=new int[len];
        for(int i=0;i<len/2;i++){
            rez[i]=nums[i];
            rez[len-1-i]=nums[i];
        }
        return rez;
    }
}