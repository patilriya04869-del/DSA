class Solution {
    public int minimumAverageDifference(int[] nums) {
        long sum = 0;
        long leftSum = 0;
        int len = nums.length;

        long minDiff = Long.MAX_VALUE;
        int rez = 0;

        for (int n : nums) {
            sum += n;
        }

        for (int i = 0; i < len; i++) {

            leftSum += nums[i];

            long leftAvg = leftSum / (i + 1);
            long rightAvg = (i == nums.length - 1) ? 0 : (sum - leftSum) / (len - i - 1);

            long diff = Math.abs(leftAvg - rightAvg);

            if (minDiff > diff) {
                minDiff = diff;
                rez = i;
            }
        }

        return rez;
    }
}