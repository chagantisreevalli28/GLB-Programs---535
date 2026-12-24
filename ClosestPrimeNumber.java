class ClosestPrimeNumber {
    public int[] closestPrimes(int left, int right) {

        boolean[] isPrime = new boolean[right + 1];

        // Initially mark all numbers as prime
        for (int i = 2; i <= right; i++) {
            isPrime[i] = true;
        }

        // Sieve of Eratosthenes
        for (int i = 2; i * i <= right; i++) {

            if (isPrime[i]) {

                for (int j = i * i; j <= right; j += i) {
                    isPrime[j] = false;
                }
            }
        }

        int first = -1;
        int second = -1;
        int minDiff = Integer.MAX_VALUE;

        // Find the closest prime pair
        int prev = -1;

        for (int i = Math.max(2, left); i <= right; i++) {

            if (isPrime[i]) {

                if (prev != -1) {

                    int diff = i - prev;

                    if (diff < minDiff) {
                        minDiff = diff;
                        first = prev;
                        second = i;
                    }

                    // Minimum possible difference between primes is 2
                    if (minDiff == 2) {
                        break;
                    }
                }

                prev = i;
            }
        }

        return new int[] { first, second };
    }
}
