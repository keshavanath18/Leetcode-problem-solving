class Solution {
    public int countWords(String[] words1, String[] words2) {
        int c=0;
        HashMap<String,Integer>map1=new HashMap<>();
        HashMap<String,Integer>map2=new HashMap<>();
        for(int i=0;i<words1.length;i++){
            map1.put(words1[i],map1.getOrDefault(words1[i],0)+1);
        }
        for(int i=0;i<words2.length;i++){
            map2.put(words2[i],map2.getOrDefault(words2[i],0)+1);
        }
        for(String i:map1.keySet()){
            if(map1.get(i)!=1){
                continue;
            }
            if(map2.containsKey(i)){
                if(map2.get(i)==1){
                    c++;
                }
            }
        }
        return c;
    }
}