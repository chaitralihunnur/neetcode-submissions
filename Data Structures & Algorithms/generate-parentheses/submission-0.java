class Solution {
    public List<String> generateParenthesis(int n) {


        List<String> res = new ArrayList<>();

        StringBuilder stack = new StringBuilder();

        backtrack(0 ,0 ,n , res, stack);

        return res;

        
    }

    private void backtrack(int startN, int endN, int n , List<String> res, StringBuilder stack){

        if(startN == endN && startN == n){
            res.add(stack.toString());
            return;
        }

        if(startN < n){

                stack.append('(');
                backtrack(startN+1, endN, n, res, stack);
                stack.deleteCharAt(stack.length() - 1);

        }


        if(endN < startN){
            stack.append(')');
            backtrack(startN, endN+1, n , res, stack);
            stack.deleteCharAt(stack.length() -1);
        }




    }








}
