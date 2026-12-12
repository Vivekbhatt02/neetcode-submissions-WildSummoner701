class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map <Integer, Integer> map = new HashMap<>();

        for(int n: nums){
            map.put(n, map.getOrDefault(n, 0)+1);
        }

        Queue<Integer> heap = new PriorityQueue<>((a,b)-> map.get(a)-map.get(b));

        for(int num: map.keySet()){
            heap.add(num);

            if(heap.size()>k){
                heap.poll();
            }
        }

        int[] arr = new int[k];

        for(int i=0 ; i<k ; i++){
            arr[i] = heap.poll();
        }

        return arr;
    }
}
