class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> numSet = new HashSet<>();
        for(int i : nums){
           numSet.add(i);
        }

        int longestRun = 0;
        for(int num : numSet){
            if(!numSet.contains(num - 1)){
                boolean seq = true;
                int seqNum = num+1;
                int run = 1;
                while(numSet.contains(seqNum)){
                    seqNum++;
                    run++;
                }
                if(run > longestRun){
                    longestRun = run;
                }
            }
        }
        return longestRun;
    }
}
