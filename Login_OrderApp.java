
import java.util.Scanner;


public class Login_OrderApp {

    
public static int verifyAcct(String un,String pw) {

    // ENCAPSULATION
    String username = "admin";
    String password = "12345";

            if (un.equals(username) && pw.equals(password))               
                return 1;

             else 
		return 0;
                           
    }
}
