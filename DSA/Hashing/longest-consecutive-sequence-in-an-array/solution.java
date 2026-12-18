class Solution {
    public int longestConsecutive(int[] nums) {
        int max = 1;
        int n = nums.length;
        Set<Integer> st = new HashSet<>();
        for(int num : nums){
            st.add(num);
        }

        for(int num : nums){
            if(!st.contains(num - 1)){
                int x = num;
                int count = 1;
                while(st.contains(x + 1)){
                    x++;
                    count++;
                }
                max = Math.max(max, count);
            }
        }
        return max;
    }
}