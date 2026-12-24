class SuperPow {

    private static final int MOD = 1337;

    public int superPow(int a, int[] b) {

        a = a % MOD;

        int result = 1;

        for (int i = 0; i < b.length; i++) {

            result = (pow(result, 10) * pow(a, b[i])) % MOD;
        }

        return result;
    }

    private int pow(int a, int n) {

        int result = 1;

        a = a % MOD;

        while (n > 0) {

            if (n % 2 == 1) {
                result = (result * a) % MOD;
            }

            a = (a * a) % MOD;

            n = n / 2;
        }

        return result;
    }
}
