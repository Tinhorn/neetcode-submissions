class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> numCount = new HashMap<>();
        for (int num : nums) {
            numCount.put(num, numCount.getOrDefault(num, 0) + 1);
        }

        // Min-heap ordered by count: least frequent number sits at the front
        PriorityQueue<Integer> heap =
            new PriorityQueue<>((a, b) -> numCount.get(a) - numCount.get(b));

        for (int num : numCount.keySet()) {
            heap.add(num);
            if (heap.size() > k) {
                heap.poll(); // throw out the least frequent
            }
        }

        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            result[i] = heap.poll();
        }
        return result;
    }
}