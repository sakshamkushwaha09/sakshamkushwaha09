import java.util.Scanner;

public class palido {
    public static void main (String[]args){

      Scanner ac = new Scanner(System.in);
        System.out.println("ek choti wali ek choti wali ka number hai:");

        int i= ac.nextInt();
        int original= i;
        int rev = 0;
        while(i!=0){
            int bb = i%10;
            rev = rev * 10 + bb;
            i=i/10;

        }
        if (original == rev){
            System.out.println("it is  a palidrone number" + original);
        }else{
            System.out.println("it is not a palidrone number" + original);
        }
            
        
    }
    
}

    

