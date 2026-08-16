class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashMap<Integer, Integer> hash = new HashMap<>();
        for(int i: nums) {
            if (hash.get(i)==null) {
                hash.put(i, 1);
            }
            else{
                return true;
            }
        }
        return false;
    }
}