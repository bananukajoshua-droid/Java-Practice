import java.util.Scanner;

public class Shop {
     public String itemName;
     public String Quantity;
     public double price;
}
 class shoptestDrive{
    public static void main(String []args){
        Scanner s=new Scanner(System.in);
        Shop products[]= new Shop[3];
        for(int i=0;i<products.length;i++) {
            products[i] = new Shop();
            System.out.println("Enter the name of item: ");
            products[i].itemName = s.next();
            System.out.println("Enter the quantity of the item: ");
            products[i].Quantity = s.next();
            System.out.println("Enter the price of the item: ");
            products[i].price = s.nextInt();
        } for(int i=0;i<products.length;i++) {
            System.out.println(products[i].itemName+" ");
            System.out.println(products[i].Quantity+" ");
            System.out.println(products[i].price+" ");
        }




     }
 }

