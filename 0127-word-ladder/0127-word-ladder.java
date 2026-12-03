class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        HashSet<String> set=new HashSet<>(wordList);
        if(!set.contains(endWord)){
            return 0;
        }
        Queue<String> q=new LinkedList<>();
        q.add(beginWord);
        int steps=1;
        set.remove(beginWord);
        while(!q.isEmpty()){
            int size=q.size();
            for(int i=0;i<size;i++){
                String word=q.poll();
                if(word.equals(endWord)){
                    return steps;
                }
                for(int j=0;j<word.length();j++){
                    char[] arr=word.toCharArray();
                    for(char ch='a';ch<='z';ch++){
                        arr[j]=ch;
                        String newWord=new String(arr);
                           if (set.contains(newWord)) {
                            q.add(newWord);
                            set.remove(newWord);
                        }
                    }
                }
            }
            steps++;
        }
        return 0;
    }
}