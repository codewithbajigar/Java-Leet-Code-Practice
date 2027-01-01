class Solution {
    public int longestConsecutive(int[] nums) {
        HashMap<Integer,Boolean> map = new HashMap<>();
        for(int i : nums){
            map.put(i,false);
        }
        for(int key : map.keySet()){
            if(map.containsKey(key-1) == false){
                map.put(key,true);
            }
        }
        int ans = 0;
        for(int key : map.keySet()){
            int max = 1;
            if(map.get(key) == true){
                while(map.containsKey(key+max) == true){
                    max++;
                }
            }
            ans = Math.max(max,ans);
        }
        return ans;
    }
}