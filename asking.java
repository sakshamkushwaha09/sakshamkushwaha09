import java.util.Scanner;

public class Asking {
    public static void main(String[]args){
        Scanner sk = new Scanner(System.in);
        System.out.print("enter your name:");
        String name = sk.nextLine();
        System.out.print("enter your age:");
        int age = sk.nextInt();
        System.out.print("enter your marks:");
        double marks = sk.nextDouble();
        sk.nextLine();
        System.out.print("enter your rollno:");
        String rollno = sk.nextLine();
        System.out.print("enter your last sem cgpa:");
        double last_sem_cgpa = sk.nextDouble();
        if (last_sem_cgpa<7.5) {
            System.out.print("not eglible for placement");
        } else {
                System.out.print("you are eglible for placement");
                
        }
        sk.close();
        
    
    }
    
}
