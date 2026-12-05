
class Solution {
    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {

        List<List<String>> ans = new ArrayList<>();

        HashSet<String> set = new HashSet<>(wordList);

        if (!set.contains(endWord)) {
            return ans;
        }

        Queue<String> q = new LinkedList<>();

        HashMap<String, List<String>> map = new HashMap<>();

        q.add(beginWord);

        set.remove(beginWord);

        boolean found = false;

        while (!q.isEmpty() && !found) {

            int size = q.size();

            HashSet<String> usedOnLevel = new HashSet<>();

            for (int i = 0; i < size; i++) {

                String word = q.poll();

                char[] arr = word.toCharArray();

                for (int j = 0; j < arr.length; j++) {

                    char original = arr[j];

                    for (char ch = 'a'; ch <= 'z'; ch++) {

                        arr[j] = ch;

                        String newWord = new String(arr);

                        if (set.contains(newWord)) {

                            if (!map.containsKey(newWord)) {
                                map.put(newWord, new ArrayList<>());
                            }

                            map.get(newWord).add(word);

                            if (!usedOnLevel.contains(newWord)) {
                                q.add(newWord);
                                usedOnLevel.add(newWord);
                            }

                            if (newWord.equals(endWord)) {
                                found = true;
                            }
                        }
                    }

                    arr[j] = original;
                }
            }

            set.removeAll(usedOnLevel);
        }

        if (found) {
            List<String> path = new ArrayList<>();
            path.add(endWord);

            dfs(endWord, beginWord, map, path, ans);
        }

        return ans;
    }

    public void dfs(String word, String beginWord,
                    HashMap<String, List<String>> map,
                    List<String> path,
                    List<List<String>> ans) {

        if (word.equals(beginWord)) {

            List<String> temp = new ArrayList<>(path);
            Collections.reverse(temp);

            ans.add(temp);
            return;
        }

        if (!map.containsKey(word)) {
            return;
        }

        for (String parent : map.get(word)) {

            path.add(parent);

            dfs(parent, beginWord, map, path, ans);

            path.remove(path.size() - 1);
        }
    }
}
