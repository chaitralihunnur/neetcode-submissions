class Solution {

    List<List<Integer>> res;
    public List<List<Integer>> combinationSum(int[] nums, int target) {

        res = new ArrayList<>();

        Arrays.sort(nums);

        dfs(nums, 0 , new ArrayList<>(), 0 , target, res);

        return res;
        
    }

    private void dfs(int[] nums, int i, List<Integer> cur, int total, int target, List<List<Integer>> res){


        if(total == target){
            res.add(new ArrayList<>(cur));
            return;
        }


        for(int j = i ; j<nums.length ; j++){

            if(total + nums[j] > target){
                return;
            }

            cur.add(nums[j]);
            dfs(nums, j, cur, total + nums[j], target, res);
            cur.remove(cur.size() -1 );


        }



    }



}
