import java.util.Scanner;

public class tugas2w7 {

    public static void main(String[] args) {
        
        Scanner ns = new Scanner(System.in);

        while (true){
        System.out.println("masukkan username= ");
        String username = ns.nextLine();
        if (username.equals("admin" ));

        System.out.println("masukkan password= ");
        String password = ns.next();
        if (password.equals("1234")) {
        
         break;
        } else {
         System.out.println("username atau pasword salah. coba lagi.");
        }


        }
    }
}