import java.util.Scanner;
import java.io.File;
//3044
public class Task5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        File file = new File("Confidential.txt");
        try {
            if (file.createNewFile()) {
                System.out.println("File created");
            } else {
                System.out.println("File already exists.");
            }
        } catch (Exception e) {
           System.out.println("error");
        }

        System.out.print("Enter designation facultu or student : ");
        String designation = sc.nextLine();
        String permissions = "";
        if (designation.equalsIgnoreCase("Faculty")) {
            permissions = "RWX (Read, write, execute)";
        }
        else if (designation.equalsIgnoreCase("Student")) {
            permissions = "R(Read Only)";
        }
        else {
            permissions = "No Access";
        }
        System.out.println("Designation: " + designation);
        System.out.println("File Name: " + file.getName());
        System.out.println("Permissions: " + permissions);
        sc.close();
    }
}