class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        check(candidates,target,0,new ArrayList<>(),result);
        return result;
    }
    public void check(int[] arr,int target,int index,List  list,List result){
        if(target==0){
            result.add(new ArrayList<>(list));
            return;
        }
        if(target<0||index==arr.length){
            return;
        }
        list.add(arr[index]);
        check(arr,target-arr[index],index,list,result);
        list.remove(list.size()-1);
        check(arr,target,index+1,list,result);
    }
}
