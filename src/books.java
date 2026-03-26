import java.util.Scanner;

public class books {
     public String title;
   public double  price;

  //  books(String title,double price){
      //  this.title=title;
       // this.price=price;
    }

class booksTestDrive{
    public static void main(String []args){
        Scanner scanner= new Scanner(System.in);
        books studies[]=new books[2];
        System.out.println("Enter the size of the array ");



        for (int k = 0; k < studies.length; k++ ){
            studies[k]=new books();
            System.out.println("Enter the title of book ");
            studies[k].title=scanner.next();
            System.out.println("Enter the price of item");
            studies[k].price=scanner.nextDouble();
            System.out.println(studies[k].price);
            System.out.println(studies[k].title);

        }

    }
}
