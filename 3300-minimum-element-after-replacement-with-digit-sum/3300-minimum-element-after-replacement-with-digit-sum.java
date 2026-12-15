class Solution {
    int min=Integer.MAX_VALUE;
    public int minElement(int[] nums) {
       for(int i=0;i<nums.length;i++){
           int n=nums[i];
           int sum=0;
           while(n>0){
              sum+=n%10;
              n/=10;
           }
           if(sum<min){
               min=sum;
           }
       } 
       return min;
    }
}