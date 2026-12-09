import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            String num = sc.next();

            if (num.equals("0")) {
                break;
            }

            String reverse = new StringBuilder(num).reverse().toString();

            if (num.equals(reverse)) {
                System.out.println("yes");
            } else {
                System.out.println("no");
            }
        }

        sc.close();
    }
}
