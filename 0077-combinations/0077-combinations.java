class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> ans= new ArrayList<>();
        solve(1,n,k,ans,new ArrayList<>());
        return ans;
    }
    void solve(int index, int n, int k, List<List<Integer>> ans, List<Integer> current){
        
            if(current.size()==k){
            ans.add(new ArrayList<>(current));
            return;
        }
        for(int i=index; i<=n; i++){
        current.add(i);
        solve(i+1,n,k,ans,current);
        current.remove(current.size()-1);
        }
    }
}