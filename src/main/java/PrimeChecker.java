public class PrimeChecker {

    public static boolean isPrime(int number) {
        if (number <= 1) {
            return false;
        }

        for (int i = 2; i < number; i++) {
            if (number % i == 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        int[] numbers = {1, 2, 4, 7, 9, 13};

        for (int number : numbers) {
            if (isPrime(number)) {
                System.out.println(number + " la so nguyen to");
            } else {
                System.out.println(number + " khong phai la so nguyen to");
            }
        }
    }
}
