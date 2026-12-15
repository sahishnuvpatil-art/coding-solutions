class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int mc=0;
        int c=0;

        for(int i =0;i<nums.length;i++){
            if(nums[i]==1){
                c++;
               
         
        }else{
            c=0;
        }
        if(c>mc)mc=c;
       
    }
     return mc;
}
}