class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> ans= new ArrayList<>();
        Arrays.sort(nums);
        Solve(0, nums, ans, new ArrayList<>());
        return ans;
    }
    void Solve(int index, int[] nums,  List<List<Integer>> ans,  List<Integer> current){
        ans.add(new ArrayList<>(current));
        for(int i=index; i<nums.length; i++){
            if(i>index && nums[i]==nums[i-1]) continue;
            current.add(nums[i]);
            Solve(i+1,nums,ans,current);
            current.remove(current.size()-1);
        }
    }
}