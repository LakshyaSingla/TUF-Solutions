class Solution {
    void func(int index, int[] candidates, int target, List<Integer> curr, List<List<Integer>> ans){
        if(target == 0){
            ans.add(new ArrayList<>(curr));
            return;
        }
        if(target < 0 || index == candidates.length) return;

        curr.add(candidates[index]);
        func(index + 1, candidates, target - candidates[index], curr, ans);
        curr.remove(curr.size() - 1);
        for(int j = index + 1; j < candidates.length; j++){
            if(candidates[j] != candidates[index]){
                func(j, candidates, target, curr, ans);
                break;
            }
        }
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        //your code goes here
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        Arrays.sort(candidates);
        func(0, candidates, target, curr, ans);
        return ans;
    }
}