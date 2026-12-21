import java.util.Scanner;

public class CRC {
    static String divide(String data, String divisor) {
        char[] bits = data.toCharArray();
        for (int i = 0; i <= bits.length - divisor.length(); i++) {
            if (bits[i] == '1') {
                for (int j = 0; j < divisor.length(); j++)
                    bits[i + j] = bits[i + j] == divisor.charAt(j) ? '0' : '1';
            }
        }
        return new String(bits, bits.length - divisor.length() + 1,
                          divisor.length() - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter data bits: ");
        String data = sc.next();
        System.out.print("Enter generator bits: ");
        String divisor = sc.next();

        String padded = data + "0".repeat(divisor.length() - 1);
        String remainder = divide(padded, divisor);
        String codeword = data + remainder;
        System.out.println("CRC remainder: " + remainder);
        System.out.println("Codeword: " + codeword);
        sc.close();
    }
}
