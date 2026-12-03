class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> res= new ArrayList<>();
        bt(1,n,k,new ArrayList<>(),res);
        return res;
    }

    void bt(int i,int n,int k,ArrayList<Integer>curr,List<List<Integer>> res){
if(curr.size()==k){
    res.add(new ArrayList<>(curr));
    return;
}

        if(i>n){
            return ;
        }
        curr.add(i);
        bt(i+1,n,k,curr,res);
        curr.remove(curr.size()-1);
        
        bt(i+1,n,k,curr,res);
        return ;
        
        
    }
}