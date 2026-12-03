class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {

        List<List<Integer>> res=new ArrayList<>();
        Arrays.sort(candidates);
        bt(0,target,candidates,new ArrayList<>(),res);
        return res;
        
    }

    void bt(int start,int tar,int arr[],List<Integer> curr, List<List<Integer>> res){
        if(tar==0){
            res.add(new ArrayList<>(curr));
            return;
        
        }
         if(start==arr.length||tar<0){
            return;
         }
        curr.add(arr[start]);
        bt(start+1,tar-arr[start],arr,curr,res);
        curr.remove(curr.size()-1);
        start=skip(start,arr);
         bt(start+1,tar,arr,curr,res);
    }

    int skip(int start,int arr[]){
        if(start==arr.length-1)
            return start;
        
        if(arr[start]==arr[start+1])
            return skip(start+1,arr);
            return start;
        
    }
}