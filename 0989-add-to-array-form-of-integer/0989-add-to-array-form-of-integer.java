class Solution {
    public List<Integer> addToArrayForm(int[] num, int k) {
        int len=num.length-1;
        List<Integer> list=new ArrayList<>();
        while(len>=0||k>0){
            if(len>=0){
                k+=num[len];
            }
            list.add(0,k%10);
            k=k/10;
            len--;
        }
        return list;
    }
}