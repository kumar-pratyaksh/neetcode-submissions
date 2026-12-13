class Solution {
    public boolean hasDuplicate(int[] nums) {
        var set = new HashSet<Integer>(nums.length>>2);
        var result = false;
        for(var a: nums) {
            if(set.contains(a)) {
                result = true;
                break;
            }
            set.add(a);
        }
        return result;
    }
}