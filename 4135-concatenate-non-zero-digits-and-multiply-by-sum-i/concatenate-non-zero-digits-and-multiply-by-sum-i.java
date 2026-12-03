class Solution {
    public long sumAndMultiply(int n) {
        int sum=0,num=0;
        int x=0;
        String str = String.valueOf(n);
        str = str.replace("0", "");
        if (!str.isEmpty()) {
     num = Integer.parseInt(str);
}
        // long num = Integer.parseInt(str);
        while(n>0){
            int m=n%10;
            sum=(sum+m);
            x=sum*10;
            n=n/10;
        }
      
        return sum*(long)num;
    }
}