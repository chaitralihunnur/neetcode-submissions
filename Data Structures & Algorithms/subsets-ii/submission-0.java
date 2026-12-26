class Solution {

    List<List<Integer>> res;
    public List<List<Integer>> subsetsWithDup(int[] nums) {

        res=new ArrayList<>();

        Arrays.sort(nums);

        backtrack(nums, new ArrayList<>(), 0);

        return res;
        
    }


    public void backtrack(int[] nums, List<Integer> subset, int i){

        res.add(new ArrayList<>(subset));

        for(int j=i; j<nums.length; j++){
            if(j>i && nums[j] == nums[j-1]){
                continue;
            }

            subset.add(nums[j]);
            backtrack(nums, subset, j+1);
            subset.remove(subset.size() -1);
        }





    }
}
