class Solution {
    public List<Integer> majorityElementTwo(int[] nums) {
        int c1 = 0, c2 = 0;
        int n1 = Integer.MAX_VALUE, n2 = Integer.MAX_VALUE;
        for(int i = 0; i < nums.length; i++){
            if(c1 == 0 && nums[i] != n2){
                c1++;
                n1 = nums[i];
            }else if(c2 == 0 && nums[i] != n1){
                c2++;
                n2 = nums[i];
            }else if(n1 == nums[i]){
                c1++;
            }else if(n2 == nums[i]){
                c2++;
            }else{
                c1--;
                c2--;
            }
        }

        List<Integer> ans = new ArrayList<>();
        int mini = nums.length / 3 + 1;
        c1 = 0;
        c2 = 0;
        for(int i = 0; i < nums.length; i++){
            if(nums[i] == n1) c1++;
            else if(nums[i] == n2) c2++;
        }
        if(c1 >= mini) ans.add(n1);
        if(c2 >= mini) ans.add(n2);
        return ans;
    }
}