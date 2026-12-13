class Solution {
    public String replaceDigits(String s) {
     char nums[] = new char[s.length()];
     for(int i=0;i<nums.length;i++){
         nums[i]= s.charAt(i);
        
     }
     for(int i=1;i<nums.length;i+=2){
        nums[i]=(char)((nums[i-1])+(nums[i] - '0'));
     }
     return new String(nums);

    }
}