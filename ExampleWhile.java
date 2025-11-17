import java.util.Scanner;

public class ExampleWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int kapasitas = 10;

        while (true) {
            System.out.println("masukkan banyak data");
            kapasitas = sc.nextInt();
            if (kapasitas < 1 || kapasitas > 10) {

                System.out.println("kapasitas harus antara 1 samoai 10, coba lagi.");

            } else {
                System.out.println("masukkan umur=");
                for (int i = 1; i <= kapasitas ; i++){
                    System.out.println("umur ke-" + i + ": ");
                    int umur = sc.nextInt();
                    System.out.println("umur yang dimasukkan: " + umur);
                }
            }
            
        }
    }
    
}
