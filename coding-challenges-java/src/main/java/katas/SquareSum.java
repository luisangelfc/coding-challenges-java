public class Kata {
    public static int squareSum(int[] n) {
        int suma = 0;
        for (int x : n) {
            suma += x * x;
        }
        return suma;
    }
}