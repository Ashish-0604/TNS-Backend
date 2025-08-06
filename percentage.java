import java.util.Scanner;

public class percentage {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
         int percent=sc.nextInt();
         if(percent>90){
            System.out.println("A Grade");
         }else if(percent<90&&percent>80){
            System.out.println("B Grade");
         }else if(percent<80&&percent>70){
            System.out.println("C Grade");
         }else if(percent<70&&percent>60){
            System.out.println("D Grade");
         }else if(percent<60){
            System.out.println("Fail");
         }
         sc.close();

         }
    }
