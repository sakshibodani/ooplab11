import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;
//25k-3044s
public class Task2 {
    static void main(String[] args) {
        String name;
        String id;
        Scanner sc= new Scanner(System.in);
        System.out.println("enter student name and id: ");
        name=sc.nextLine();
        id=sc.nextLine();
        File f=new File(name+ ".txt");
        ArrayList<String> courses=new ArrayList<>();
        System.out.println("enter pf lab marks");
        int pfLab=sc.nextInt();
        System.out.println("enter pf theory marks:");
        int pfTh=sc.nextInt();
        int TotalCredits=0; int maxCreds=15;
        courses.add("PF Theory");
        courses.add("PF lAB");
        TotalCredits=TotalCredits+6;
       if(pfLab>=50 && pfTh>=50){
           if(TotalCredits+6 <= maxCreds){
               courses.add("Oop theory");
               courses.add("oop lab");
               TotalCredits+=6;
           }
           else {
               System.out.println("course limit exceeded");
           }
       }
       else{
           System.out.println("Student not eligible for oop");
       }
       try{
           BufferedWriter w= new BufferedWriter(new FileWriter(f));
           w.write("student name: "+ name);
           w.newLine();
           w.write("Student id: "+id);
           w.newLine();
           w.write("total credits: "+  TotalCredits);
           w.newLine();
           for(String c: courses){
               w.write(" - " +c);
               w.newLine();
           }
           w.close();
           BufferedReader r = new BufferedReader(new FileReader(f));
           String line;

           while ((line = r.readLine()) != null) {
               System.out.println(line);
           }

           r.close();
       }catch (IOException e) {
           System.out.println("error");
       }
       sc.close();
    }
}
