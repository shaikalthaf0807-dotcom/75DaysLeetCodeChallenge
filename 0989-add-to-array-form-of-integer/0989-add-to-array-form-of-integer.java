class Solution {
    public List<Integer> addToArrayForm(int[] num, int k) {
        int len=num.length-1;
        List<Integer> list=new ArrayList<>();
        while(len>=0||k>0){
            if(len>=0){
                k+=num[len];
                len--;
            }
            list.add(k%10);
            k/=10;
            
        }
        Collections.reverse(list);
        return list;
    }
}