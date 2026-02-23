import java.util.Random;
import java.util.Arrays;

public class mcsPrac2 {

    // for  O(n^3)
    static int mcsOn3(int[] X) {
        int n = X.length;
        int maxSoFar = 0;
        for (int low = 0; low < n; low++) {
            for (int high = low; high < n; high++) {
                int sum = 0;
                for (int r = low; r < high; r++) {
                    sum += X[r];
                    if (sum > maxSoFar) {
                        maxSoFar = sum;
                    }
                }
            }
        }
        return maxSoFar;
    }

    //  for O(n^2) A
    static int mcsOn2A(int[] X) {
        int n = X.length;
        int maxSoFar = 0;
        for (int low = 0; low < n; low++) {
            int sum = 0;
            for (int r = low; r < n; r++) {
                sum += X[r];
                if (sum > maxSoFar) {
                    maxSoFar = sum;
                }
            }
        }
        return maxSoFar;
    }

    // for  O(n^2) B
    static int mcsOn2B(int[] X) {
        int n = X.length;
        int[] sumTo = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            sumTo[i] = sumTo[i - 1] + X[i - 1];
        }
        int maxSoFar = 0;
        for (int low = 0; low < n; low++) {
            for (int high = low; high < n; high++) {
                int sum = sumTo[high + 1] - sumTo[low];
                if (sum > maxSoFar) {
                    maxSoFar = sum;
                }
            }
        }
        return maxSoFar;
    }

    //  for O(n log n) divide-and-conquer
    static int maxStraddle(int[] X, int low, int high) {
        int middle = (low + high) / 2;

        int sum = 0, maxSoFarLeft = 0;
        for (int i = middle; i >= low; i--) {
            sum += X[i];
            if (sum > maxSoFarLeft) {
                maxSoFarLeft = sum;
            }
        }

        sum = 0;
        int maxSoFarRight = 0;
        for (int i = middle + 1; i <= high; i++) {
            sum += X[i];
            if (sum > maxSoFarRight) {
                maxSoFarRight = sum;
            }
        }

        return maxSoFarLeft + maxSoFarRight;
    }

    //  for O(n log n) divide and conquer
    static int mcsOnlogn(int[] X, int low, int high) {
        if (low > high) return 0;
        if (low == high) return Math.max(0, X[low]);

        int middle = (low + high) / 2;
        int mLeft = mcsOnlogn(X, low, middle);
        int mRight = mcsOnlogn(X, middle + 1, high);
        int mStraddle = maxStraddle(X, low, high);

        return Math.max(Math.max(mLeft, mRight), mStraddle);
    }

    //
    static int mcsOn(int[] X) {
        int maxSoFar = 0;
        int maxToHere = 0;
        for (int i = 0; i < X.length; i++) {
            maxToHere = Math.max(maxToHere + X[i], 0);
            maxSoFar = Math.max(maxSoFar, maxToHere);
        }
        return maxSoFar;
    }

    //
    static int[] generateArray(int n) {
        Random rand = new Random();
        int[] X = new int[n];
        for (int k = 0; k < n; k++) {
            int value = rand.nextInt(n) + 1;   // randint(1,n)
            int sign = (rand.nextInt(2) == 0) ? 1 : -1; // (-1)**randint(2,4)
            X[k] = value * sign;
        }
        return X;
    }

    public static void main(String[] args) {
        int n = 20;
        int[] X = generateArray(n);

        int countP = 0, countM = 0;
        for (int x : X) {
            if (x < 0) countM++;
            else countP++;
        }

        System.out.println("countM = " + countM + "  countP = " + countP);
        System.out.println(Arrays.toString(X));

        System.out.println(mcsOn3(X));
        System.out.println(mcsOn2A(X));
        System.out.println(mcsOn2B(X));
        System.out.println(mcsOn(X));
        System.out.println(mcsOnlogn(X, 0, X.length - 1));

        System.out.println("--------------------");
    }
}
