class CountCollisionOnMonkeyOfaPolygon {
    public int monkeyMove(int n) {

        long mod = 1000000007;

        long result = 1;
        long base = 2;

        int power = n;

        while (power > 0) {

            if (power % 2 == 1) {
                result = (result * base) % mod;
            }

            base = (base * base) % mod;
            power = power / 2;
        }

        result = (result - 2 + mod) % mod;

        return (int) result;
    }
}
