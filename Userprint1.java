import java.util.Scanner;
public class Userprint1{
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        String name;
        double cgp;
        int number;

        // User Input
        
        System.out.print("Enter your Name: ");
        name= input.nextLine();
        System.out.print("Enter any CGP: ");
        cgp= input.nextDouble();
        System.out.print("Enter your mark: ");
        number= input.nextInt();

        //Output Printing

        System.out.println("Name: "+name);
        System.out.println("Mark: "+number);
        System.out.println("CGP: "+cgp);

    }
}