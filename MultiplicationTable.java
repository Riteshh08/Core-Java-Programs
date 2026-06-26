
import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args){

        System.out.println("Enter Your Number: ");
        Scanner sc = new Scanner (System.in);
        
        int a = sc.nextInt();

        for(int i=1; i<=10; i++){
            System.out.println(a*i);

        }
    }
}
