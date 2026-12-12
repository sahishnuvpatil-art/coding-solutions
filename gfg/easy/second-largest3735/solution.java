class Solution {
    public int getSecondLargest(int[] arr) {
       int n=arr.length;
       if (n < 2) return -1;
       int lar=arr[0];
       int slar=Integer.MIN_VALUE;
       for(int i=1;i<n;i++){
           if(arr[i]>lar){
               slar=lar;
               lar=arr[i];
           }
               
           else if(arr[i]<lar && arr[i]>slar)slar=arr[i];
       }
       
       return (slar == Integer.MIN_VALUE) ? -1 : slar;
        
    }
}