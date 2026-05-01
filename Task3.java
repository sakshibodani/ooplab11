import java.util.Scanner;
//3044
public class Task3<T,U> {
    private T username;
    private U password;
    private final String storedUsername = "sashi";
    private final String storedPassword = "0610";

    public Task3(T username, U password) {
        this.password = password;
        this.username = username;
    }

    public void validate() {
        String user = username.toString();
        String pass = password.toString();
        if (user.equals(storedUsername) && pass.equals(storedPassword)) {
            System.out.println("login successful");

        } else {
            System.out.println("wrong password or username");
            System.exit(0);
        }
    }
}
class login{
    static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter username: ");
        String user=sc.nextLine();
        System.out.println("enter password");
        String pass=sc.nextLine();
        Task3<String, String>  log=new Task3<>(user,pass);
        log.validate();
        sc.close();
    }
}
