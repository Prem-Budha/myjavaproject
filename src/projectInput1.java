import java.util.Scanner;
public class projectInput1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int a= input.nextInt();

        if(a>0){
            System.out.println("You entered a number is positive.");
        }
        else {
            System.out.println("You entered a number is negative.");
        }

    }
}
