class Solution {
    public int countMajoritySubarrays(int[] nums, int target) {

        int count = 0;

        for (int i = 0; i < nums.length; i++) {

            int freq = 0;

            for (int j = i; j < nums.length; j++) {

                if (nums[j] == target) {
                    freq++;
                }

                int length = j - i + 1;

                if (freq * 2 > length) {
                    count++;
                }
            }
        }

        return count;
    }
}
