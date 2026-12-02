class Solution {
      public static void main(String[] args) {
            int[] nums = {5, 7, 7, 8, 8, 10};
            int target = 7;

            int[] result = searchRange(nums, target);
            System.out.println(Arrays.toString(result)); // Output: [3, 4]
        }

        public static int[] searchRange(int[] nums, int target) {
            int[] ans = {-1, -1};

            // Check for first occurrence
            int start = search(nums, target, true);
            // Check for last occurrence
            int end = search(nums, target, false);

            ans[0] = start;
            ans[1] = end;

            return ans;
        }

        // Returns the index value of target
        static int search(int[] nums, int target, boolean findStartIndex) {
            int ans = -1;
            int start = 0;
            int end = nums.length - 1;

            while (start <= end) {
                // Find the middle element (prevents integer overflow)
                int mid = start + (end - start) / 2;

                if (target < nums[mid]) {
                    end = mid - 1;
                } else if (target > nums[mid]) {
                    start = mid + 1;
                } else {
                    // Potential answer found
                    ans = mid;
                    if (findStartIndex) {
                        end = mid - 1; // Look on the left side
                    } else {
                        start = mid + 1; // Look on the right side
                    }
                }
            }

            return ans;
        }
    


}