class Solution {
    public int[] recoverOrder(int[] order, int[] friends) {
        boolean[] isFriend=new boolean[order.length+1];
        for(int id:friends){
            isFriend[id]=true;
        }
        int[] arr=new int[friends.length];
        int k=0;
        for(int id:order){
            if(isFriend[id]){
                arr[k++]=id;
            }
        }
        return arr;
    }
}