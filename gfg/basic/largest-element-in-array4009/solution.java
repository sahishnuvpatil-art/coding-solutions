class Solution {
    public static int largest(int[] arr) {
        int agrim=arr.length;
        int max=arr[0];
        for(int i=0;i<agrim;i++){
             max=Math.max(max,arr[i]);
        }
        return max;
    }
}
