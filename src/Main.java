import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] godine = new int[7];

        System.out.println("***Unos godina*****");
        for (int i = 0; i < godine.length; i++) {
            System.out.print("Unesi godinu: ");
            godine[i] = sc.nextInt();
        }

        System.out.println("***Ispis prijestupnih*****");
        for (int i = 0; i < godine.length; i++) {
            if (godine[i] % 400 == 0) {
                System.out.println(godine[i] + " je prijestupna");
            } else if (godine[i] % 100 == 0) {
                System.out.println(godine[i] + " nije prijestupna");
            } else if (godine[i] % 4 == 0) {
                System.out.println(godine[i] + " je prijestupna");
            } else {
                System.out.println(godine[i] + " nije prijestupna");
            }
        }
    }
}