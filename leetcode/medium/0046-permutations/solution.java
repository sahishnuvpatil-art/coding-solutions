class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> list = new ArrayList<>();
        Set<Integer> set = new HashSet<>();
        List<Integer> temp = new ArrayList<>();
        solve(nums,set,temp,list);
        return list;
    }
    private void solve(int[] arr,Set<Integer> set,List<Integer> temp,List<List<Integer>> list){
        if(temp.size() == arr.length){
            list.add(new ArrayList(temp));
            return;
        }
        for(int i=0;i<arr.length;i++){
            if(!set.contains(arr[i])){
                temp.add(arr[i]);
                set.add(arr[i]);
                solve(arr,set,temp,list);
                set.remove(arr[i]);
                temp.remove(temp.size()-1);
            }
        }
    }

}