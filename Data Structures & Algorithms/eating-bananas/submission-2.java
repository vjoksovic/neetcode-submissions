class Solution {
      public static int minEatingSpeed(int[] piles, int h) {
        Arrays.sort(piles);
        int speed = 0;
        int l = 1;
        int r = piles[piles.length - 1];
        while (l <= r) {
            int m = (l + r) / 2;
            if (eat(piles, m, h)) {
                r = m - 1;
                speed = m;
            } else {
                l = m + 1;
            }
        }
        return speed;
    }

    private static boolean eat(int[] piles, int speed, int h) {
        int hours = 0;
        for (int i = 0; i < piles.length; i++) {
            hours += piles[i]/speed;
            if (piles[i]%speed>0)
                hours++;
        }
        return hours <= h;
    }

}
