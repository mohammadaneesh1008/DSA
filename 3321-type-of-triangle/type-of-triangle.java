class Solution {
    public String triangleType(int[] nums) {

        // Dekho isme ye do approach hai jinka use kiya hai maine samjhe

        if((nums[0]+nums[1])<=nums[2] || (nums[1]+nums[2])<=nums[0] || (nums[0]+nums[2])<=nums[1]) return "none";

        // HashSet<Integer> set = new HashSet<>();
        // for(int x : nums) set.add(x);
        // if(set.size()==1) return "equilateral";
        // else if(set.size()==2) return "isosceles";
        // return "scalene";
        
        if(nums[0]==nums[1] && nums[1]==nums[2] && nums[0]==nums[2]) return "equilateral";
        else if(nums[0]==nums[1] || nums[1]==nums[2] || nums[0]==nums[2]) return "isosceles";
        return "scalene";
    }
}