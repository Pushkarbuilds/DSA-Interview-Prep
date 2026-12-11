import java.util.*;
class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        return new AbstractList<List<String>>() {
            List<List<String>> result;

            public int size() {
                init();
                return result.size();
            }

            public List<String> get(int idx) {
                init();
                return result.get(idx);
            }

            public void init() {
                if (result != null) return;

                HashMap<String, List<String>> myMap = new HashMap<>();

                for (String str : strs) {
                    char[] charArr = str.toCharArray();

                    Arrays.sort(charArr);
                    String key = new String(charArr);

                    myMap.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
                }

                result = new ArrayList<>(myMap.values());
            }
        };
    }
}