package numbers;

public class DecimalToBinary {
    public static void main(String[] args) {
        decimalToBinary(13);
    }

    static void decimalToBinary(int n) {

        String binary = "";

        while (n > 0) {

            int rem = n % 2;

            binary = rem + binary;

            n = n / 2;
        }

        System.out.println(binary);
    }
}