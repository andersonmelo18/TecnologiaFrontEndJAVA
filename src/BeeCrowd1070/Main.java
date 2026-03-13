package BeeCrowd1070;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();

        int contador = 0;

        while (contador < 6) {

            if (x % 2 != 0) {
                System.out.println(x);
                contador++;
            }

            x++;
        }

        sc.close();
    }
}
