import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;
//25k-3044 lab11
public class Task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();
        File f = new File("items.txt");
        try {
            System.out.println("Enter 5 elements: ");
            for (int i = 0; i < 5; i++) {
                list.add(sc.nextLine());
            }

            BufferedWriter w = new BufferedWriter(new FileWriter(f));
            for (String item : list) {
                w.write(item);
                w.newLine();
            }
            w.close();
            BufferedReader r = new BufferedReader(new FileReader(f));
            String line;
            while ((line = r.readLine()) != null) {
                System.out.println(line);
            }
            r.close();
            if (f.delete()) {
                System.out.println("File deleted");
            } else {
                System.out.println("File could not be deleted.");
            }

        } catch (IOException e) {
            System.out.println("error");
        }

        sc.close();
    }
}


