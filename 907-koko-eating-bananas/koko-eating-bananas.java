class Solution {
    // Sabse bada pile nikalne ke liye helper function
    public static int findMax(int[] piles) {
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < piles.length; i++) {
            if (piles[i] > max) {
                max = piles[i];
            }
        }
        return max;
    }

    // Di gayi speed (hourly) par total kitne ghante lagenge
    public static long calculateTotalHours(int[] piles, int hourly) {
        long totalHours = 0;
        for (int i = 0; i < piles.length; i++) {
            // Ceiling value nikalne ka simple tarika
            int hoursForThisPile = (piles[i] + hourly - 1) / hourly;
            totalHours = totalHours + hoursForThisPile;
        }
        return totalHours;
    }

    public int minEatingSpeed(int[] piles, int h) {
        int low = 1;
        int high = findMax(piles);
        int ans = high;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            long totalHours = calculateTotalHours(piles, mid);

            if (totalHours <= h) {
                ans = mid;       // Yeh ek valid speed hai, store kar lo
                high = mid - 1;  // Aur choti (minimum) speed dhoondho
            } else {
                low = mid + 1;   // Time zyada lag raha hai, speed badhao
            }
        }
        return ans;
    }
}