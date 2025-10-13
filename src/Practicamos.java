import java.util.Scanner;

public class Practicamos {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int num;
        boolean numPrimo = true;

        System.out.println("Introduce un número: ");
        num = sc.nextInt();

        if (num <= 1) {
            numPrimo = false;
        }else {
            for (int i = 2; i <= num / 2 && numPrimo; i++) {
                if (num % 1 == 0) {
                    numPrimo = false;
                }
            }

        }
    }
}