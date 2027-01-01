class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int i : nums){
            set.add(i);
        }
        int ans = 0;
        for(int key : set){
            if(!set.contains(key-1)){
                int currentStreak = 1;
                while(set.contains(key + currentStreak)){
                    currentStreak++;
                }
                ans = Math.max(ans,currentStreak);
            }
        }
        return ans;
    }
}