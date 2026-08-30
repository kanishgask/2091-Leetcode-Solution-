class Solution {
    public int minimumDeletions(int[] nums) {
        int n = nums.length;

        int minIndex = 0;
        int maxIndex = 0;

        // Find positions of minimum and maximum
        for (int i = 1; i < n; i++) {
            if (nums[i] < nums[minIndex]) {
                minIndex = i;
            }

            if (nums[i] > nums[maxIndex]) {
                maxIndex = i;
            }
        }

        // Make minIndex the smaller index
        int left = Math.min(minIndex, maxIndex);
        int right = Math.max(minIndex, maxIndex);

        // Option 1: Remove both from the front
        int removeFront = right + 1;

        // Option 2: Remove both from the back
        int removeBack = n - left;

        // Option 3: Remove left one from front and right one from back
        int removeBothEnds = (left + 1) + (n - right);

        return Math.min(removeFront, Math.min(removeBack, removeBothEnds));
    }
}
