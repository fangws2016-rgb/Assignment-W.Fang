public class AlgorithmsWithLoops
{
    // Lab U4.8. AP 2.9, AP 2.10, IB B2.3.3. 100 points.
    // Extra credit (U4.8 and U4.9) is further down - finish the three required problems first.

    /**
     * Returns the sum of all ODD integers from 1 to n.
     * addOdds(10) returns 25   (1 + 3 + 5 + 7 + 9)
     */
    public static int addOdds(int n)
    {
        int total = 0;
        for (int i =1; i<=n; i+=2){
            total+=i;
        }
        return total;
    }

    /**
     * Builds and RETURNS a String showing 1..n added together and their total.
     * printSumUpTo(6) returns "1 + 2 + 3 + 4 + 5 + 6 = 21"
     *
     * NOTE the return type. This method RETURNS a String - it does not print.
     * The separator goes BETWEEN the numbers, not after every one.
     */
    public static String printSumUpTo(int n)
    {
        int answer = 0;
        String bob = "";
        for (int i = 1; i<n; i++){
            bob+= i+" + ";
            answer+=i;
        }
        answer+=n;
        bob += n+" = " +answer;
        return bob;
    }

    /**
     * Returns true when n is a perfect square.
     * You may NOT use arrays, nested loops, Math methods, or any arithmetic
     * except addition.
     *
     * Use this property: for any integer x >= 1, x squared is the sum of the
     * odd integers starting at 1:      1 + 3 + ... + (2x - 1) = x squared
     *
     * isPerfectSquare(25) is true.  isPerfectSquare(24) is false.
     */
    public static boolean isPerfectSquare(int n)
    {
        boolean answer = false;
        for (int i =1; i<n; i++) {
            int input = 2*i-1;
            int xSquared = AlgorithmsWithLoops.addOdds(input);
            if (xSquared==n){
                return answer = true;
            }
        }
        return answer;
    }

    // =====================================================================
    //  EXTRA CREDIT - only after the three problems above are done.
    //  Every stub below already compiles and returns a placeholder.
    // =====================================================================

    // ---------- Lab U4.8 extra credit ----------

    /**
     * Returns true when number is a PERFECT number: it equals the sum of its
     * proper divisors (every divisor smaller than itself).
     * 6 = 1 + 2 + 3, so isPerfect(6) is true. 28 is the next one.
     * isPerfect(12) is false (1 + 2 + 3 + 4 + 6 = 16).
     */
    public static boolean isPerfect(int number)
    {
        int checker = 0;
        for (int i = 1; i<number; i++){
            if (number%i == 0){
                checker+=i;
            }
        }
        if (checker == number){
            return true;
        }
        else{
            return false;
        }
    }

    /**
     * Returns the nth Fibonacci number, ITERATIVELY - no recursion.
     * fibonacci(0) is 0, fibonacci(1) is 1, and each one after that is the sum
     * of the two before it:  0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55, ...
     * fibonacci(10) returns 55.
     *
     * Hint: two rolling variables. Compare with your recursive CodingBat version.
     */
    public static int fibonacci(int n)
    {
        int secondLast = 0;
        int tempoarySecondLast = 0;
        int firstLast=1;
        for (int i = 2; i<=n; i++){
            tempoarySecondLast = secondLast;
            secondLast = firstLast;
            firstLast=tempoarySecondLast+firstLast;
        }
        return firstLast;
    }

    // ---------- Lab U4.9 extra credit - 10 points each ----------

    /**
     * Heron's method. Estimates the square root of n (n > 0) by repeated averaging:
     * start with guess = n, then replace guess with (guess + n / guess) / 2.
     * Stop when the guess changes by less than 0.000001, and return it.
     *
     * Do NOT use Math.sqrt in this method - main compares your answer with it.
     */
    public static double heronSqrt(double n)
    {
        double guess = 0.1;
        for (int i =1; i>0; i++){
            if (Math.abs(guess *guess - n)>0.000001){
                guess = (guess+n/guess)/2;
            }
            else{
                break;
            }
        }
        return guess;
    }

    /**
     * Approximates e to the power x with the series
     *      1 + x + x^2/2! + x^3/3! + x^4/4! + ...
     * Add terms until the next term is smaller than 0.000001.
     *
     * Keep a running power and a running factorial. Use double for both -
     * factorials overflow an int very quickly (13! is already too big).
     * Do NOT use Math.exp or Math.pow in this method.
     */
    public static double expSeries(double x)
    {
        double nextTerm =1;
        double total = 1.0;
        for (int i = 1; nextTerm>0.000001; i++){
            double xComponent = 1.0;
            double iFactorial = 1.0;
            for (int k = 1; k<=i; k++){
                xComponent = xComponent * x;
            }
            for (int j = 1; j<=i; j++){
                iFactorial = iFactorial*j;
            }
            nextTerm = xComponent*x/iFactorial*(i+1);
            total +=xComponent/iFactorial;
        }
        return total;
    }

    /**
     * Estimates PI by simulation. Generate `points` random points (x, y) with
     * x and y each from Math.random(), so every point is in the unit square.
     * Count the points inside the quarter circle: x*x + y*y <= 1.
     * The fraction inside approaches PI / 4, so return 4 times that fraction.
     *
     * main tries 1,000, 100,000 and 1,000,000 points. How does the estimate improve?
     */
    public static double estimatePi(int points)
    {
        int counter = 0;
        for (int i = 1; i<=points; i++){
            double x = Math.random();
            double y = Math.random();
            if ((x*x + y*y)<=1){
                counter++;
            }
        }
        return (double) counter/points * 4;
    }

    public static void main(String[] args)
    {
        System.out.println(addOdds(10));            // expect 25
        System.out.println(printSumUpTo(6));        // expect 1 + 2 + ... = 21
        System.out.println(isPerfectSquare(25));    // expect true
        System.out.println(isPerfectSquare(24));    // expect false

        System.out.println();
        System.out.println("--- Extra credit ---");
        System.out.println(isPerfect(6));           // expect true
        System.out.println(isPerfect(28));          // expect true
        System.out.println(isPerfect(12));          // expect false
        System.out.println(fibonacci(10));          // expect 55

        System.out.println(heronSqrt(2) + "  vs Math.sqrt: " + Math.sqrt(2));
        System.out.println(expSeries(1) + "  vs Math.exp:  " + Math.exp(1));
        System.out.println(estimatePi(1000) + "  (1,000 points)");
        System.out.println(estimatePi(100000) + "  (100,000 points)");
        System.out.println(estimatePi(1000000) + "  (1,000,000 points)   vs Math.PI: " + Math.PI);
    }
}
