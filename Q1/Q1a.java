import java.util.*;

public class Q1a {

    public static int maxPoints(int[][] customerLocations) {
        int total = customerLocations.length;
        if (total <= 2) return total;

        int maxCount = 1;

        for (int i = 0; i < total; i++) {
            Map<String, Integer> slopeCount = new HashMap<>();
            int samePoint = 1;
            int localMax  = 0;

            for (int j = 0; j < total; j++) {
                if (i == j) continue;

                int deltaX = customerLocations[j][0] - customerLocations[i][0];
                int deltaY = customerLocations[j][1] - customerLocations[i][1];

                if (deltaX == 0 && deltaY == 0) {
                    samePoint++;
                    continue;
                }

                int divisor = gcd(Math.abs(deltaX), Math.abs(deltaY));
                deltaX /= divisor;
                deltaY /= divisor;

                if (deltaX < 0) {
                    deltaX = -deltaX;
                    deltaY = -deltaY;
                } else if (deltaX == 0) {
                    deltaY = Math.abs(deltaY);
                }

                String slope = deltaY + "/" + deltaX;
                int updated  = slopeCount.getOrDefault(slope, 0) + 1;
                slopeCount.put(slope, updated);

                if (updated > localMax) localMax = updated;
            }

            int candidate = localMax + samePoint;
            if (candidate > maxCount) maxCount = candidate;
            if (samePoint > maxCount) maxCount = samePoint;
        }

        return maxCount;
    }

    static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public static void main(String[] args) {
        System.out.println(maxPoints(new int[][]{{1,1},{2,2},{3,3}}));
        System.out.println(maxPoints(new int[][]{{1,1},{3,2},{5,3},{4,1},{2,3},{1,4}}));
    }
}