public class Task8 {

    public static int cumulativeVarargsSum(int... numbers) {
        int totalSum = 0;

        for (int n : numbers) {
            int seriesSum = 0;
            StringBuilder breakdown = new StringBuilder();

            if (n > 0) {
                seriesSum = n * (n + 1) / 2;
                for (int i = 1; i <= n; i++) {
                    if (i > 1) {
                        breakdown.append("+");
                    }
                    breakdown.append(i);
                }
            } else {
                breakdown.append("0");
            }

            totalSum += seriesSum;
            System.out.println(n + " = (" + breakdown + ") -> " + seriesSum
                    + " | Cumulative sum: " + totalSum);
        }

        return totalSum;
    }

    public static void main(String[] args) {
        int result = cumulativeVarargsSum(4, 5, 10);
        System.out.println("Total sum of all parameters: " + result);
    }
}