class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        HashMap<Character,Integer> map=new HashMap<>();
         int count=0;
        for(int i=0;i<chars.length();i++){
            map.put(chars.charAt(i),limits[i]);
        }
        for(char ch:word.toCharArray()){
            if(map.containsKey(ch) && map.get(ch)>0){
                count=count+1;
                  map.put(ch,map.get(ch)-1);
            }else if(map.containsKey(ch) && map.get(ch)==0){
                count=count+0;
            }else{
                count=count+0;
            }
        }
        return count;
         }
    }