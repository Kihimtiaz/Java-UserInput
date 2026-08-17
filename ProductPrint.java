import java.util.Scanner;
public class ProductPrint{
    public static void main(String[] args){
        Scanner input= new Scanner(System.in);
        
        int id;
        String title;
        double price;
        String des;
        String Category;

        //User Input

        System.out.print("Enter the product Title:");
        title=input.nextLine();
        System.out.print("Enter the product Category:");
        Category=input.nextLine();
        System.out.print("Enter the product ID:");
        id=input.nextInt();
        System.out.print("Enter the product Price:");
        price=input.nextDouble();
        input.nextLine();
        System.out.print("Enter the product Description:");
        des=input.nextLine();

        //Output printing

        System.out.println("Product Title: "+title);
        System.out.println("Product Category: "+Category);
        System.out.println("Product ID: "+id);
        System.out.println("Product Price: "+price);
        System.out.println("Product Description: "+des);
        
    }
}
