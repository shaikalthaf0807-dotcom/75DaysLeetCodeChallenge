class Solution {
    public int singleNumber(int[] nums) {
       int singleDigit=0;
       Map<Integer,Integer> map=new HashMap<>();
       for(int i=0;i<nums.length;i++){
        map.put(nums[i],map.getOrDefault(nums[i],0)+1);
       } 

       for(Map.Entry<Integer,Integer> entry:map.entrySet()){
            if(entry.getValue()==1){
                singleDigit=entry.getKey();
            }
       }
       return singleDigit;
    }
}