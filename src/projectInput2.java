import java.util.Scanner;

public class projectInput2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your age :");
        int age= input.nextInt();

        if ( age > 18){
            Scanner input2 = new Scanner(System.in);
            System.out.print("You are eligible for votting But Dou you have votter card: ");
            String card = input2.nextLine();

            if (card.equals("Yes") || card.equals("yes")){
                System.out.println("You can vote.");
            }

            else {
                System.out.println("You have to create your card.");
            }
        }

        else {
            System.out.println("You are not eligibble for vote");
        }

    }
}