class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int num : nums) set.add(num);

        int ans = 0;
        for(int num : set){
            int len = 0;

            if(!set.contains(num - 1)){
                while(set.contains(num)){
                    num++;
                    len++;
                }
            }

            ans = Math.max(ans, len);
        }

        return ans;
    }
}