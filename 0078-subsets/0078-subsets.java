class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans= new  ArrayList<>();
        Solve(0,nums,ans,new ArrayList<>());
        return ans;
    }
    void Solve(int index, int[]nums, List<List<Integer>> ans, List<Integer> current){
        if(index==nums.length){
            ans.add(new ArrayList<>(current));
            return;
        }
        current.add(nums[index]);
        Solve(index+1,nums,ans,current);
        current.remove(current.size()-1);
        Solve(index+1,nums,ans,current);
    }
}