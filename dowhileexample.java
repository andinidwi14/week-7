import java.util.Scanner;

public class dowhileexample {
    public static void main(String[] args) {
        
        Scanner ns = new Scanner(System.in);
        String cf;

        do {
            System.out.println("Menu");
            System.out.println("1.Segitiga");
            System.out.println("2. persegi");

            System.out.println("masukkan pilihan");
            int pilihan = ns.nextInt();
            ns.nextInt();

            switch (pilihan) {
                case 1:
                System.out.println("Segitiga");
                    break;
                case 2:
                System.out.println("Persegi");
                    break;
                case 3: 

                    break;
                default:

                    break;
            }

            System.out.println("Apakah anda ingin mengulang? ya/no");
            cf = ns.nextLine();

        } while (cf.equalsIgnoreCase("ya"));
            
        

    }
    
}
