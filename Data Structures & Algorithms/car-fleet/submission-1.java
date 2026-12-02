class Solution {
    public static int carFleet(int target, int[] position, int[] speed) {
        int res = 1;
        int[][] cars = new int[position.length][2];
        for (int i = 0; i < position.length; i++) {
            cars[i][0] = position[i];
            cars[i][1] = speed[i];
        }
        Arrays.sort(cars, (a, b) -> Integer.compare(b[0], a[0]));
        double step = (double) (target-cars[0][0])/cars[0][1];
        for (int i = 1; i < cars.length; i++) {
            double next = (double) (target-cars[i][0])/cars[i][1];
            if (next > step) {
                step = next;
                res++;
            }
        }
        return res;
    }
}
