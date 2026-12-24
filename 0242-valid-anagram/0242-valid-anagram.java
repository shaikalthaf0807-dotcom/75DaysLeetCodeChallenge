class Solution {
    public boolean isAnagram(String s, String t) {
       if(s.length()!=t.length()) return false;

    //    char[] arr1=s.toCharArray();
    //    char[] arr2=t.toCharArray();

    //    Arrays.sort(arr1);
    //    Arrays.sort(arr2);

    //    for(int i=0;i<arr1.length;i++){
    //     char ch1=arr1[i];
    //     char ch2=arr2[i];
    //     if(ch1==ch2){
    //         continue;
    //     }else{
    //         return false;
    //     }
    //    }
    //    return true; 
    Map<Character,Integer> map=new HashMap<>();
    for(int i=0;i<s.length();i++){
        map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
    }
    for(int z=0;z<t.length();z++){
        char ch=t.charAt(z);

        if(!map.containsKey(ch)){
            return false;
        }
        map.put(ch,map.get(ch)-1);

        if(map.get(ch)==0){
            map.remove(ch);
        }
    }
    return map.isEmpty();
    }
}