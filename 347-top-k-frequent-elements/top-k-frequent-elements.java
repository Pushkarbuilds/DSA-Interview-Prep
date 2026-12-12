class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);

        }
        List<Integer>[] arr = new List[nums.length + 1];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = new ArrayList<>();
        }
        for (int num : map.keySet()) {
            arr[map.get(num)].add(num);
        }
        List<Integer> res = new ArrayList<>();
        for (int i = arr.length - 1; i >= 0 && res.size() < k; i--) {
            res.addAll(arr[i]);
        }
        return res.stream().mapToInt(Integer::intValue).toArray();

    }
}