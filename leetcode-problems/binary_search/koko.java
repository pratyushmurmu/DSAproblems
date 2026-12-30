public class koko {
    public int minEatingSpeed(int[] piles, int h) {
        int low = 1;
        int high = 0;
        for (int p : piles) {
            high = Math.max(high, p);
        }
        while (low < high) {
            int mid = low + (high - low) / 2;
            long totalH = 0;

            for (int p : piles) {
                totalH += (p + mid - 1) / mid;
            }
            if (totalH <= h) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }
    public static void main(String[] args) {
        koko sol = new koko();

        int[] piles1 = {3, 6, 7, 11};
        int h1 = 8;
        System.out.println("Output 1: " + sol.minEatingSpeed(piles1, h1)); // Expected: 4

        int[] piles2 = {30, 11, 23, 4, 20};
        int h2 = 6;
        System.out.println("Output 2: " + sol.minEatingSpeed(piles2, h2)); // Expected: 23
    }
}