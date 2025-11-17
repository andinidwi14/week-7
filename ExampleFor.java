import java.util.Scanner;

public class ExampleFor {
    public static void main(String[] args) {
        Scanner newScan = new Scanner(System.in);
        System.out.println("Masukan jumlah mhs= ");
        int jData = newScan.nextInt();
        newScan.nextLine();

        for (int u = 0; u < jData; u++){
            System.out.println("MAsukkan Nama ke: " + ( u + 1));
            String nm = newScan.nextLine();
        }
    }
    
}
