public class arrays {
    double num;
    arrays(double num){
        this.num=num;
    }
}
 class numbersTestDrive{
public static void main(String []args){
    arrays[][] numbers=new arrays[2][2];
    arrays num1= new arrays(5);
    arrays num2= new arrays(2);
    arrays num3= new arrays(3);
    arrays num4= new arrays(2);

    numbers[0][0]=num1;
    numbers[0][1]=num2;
    numbers[1][0]=num3;
    numbers[1][1]=num4;

    for(int i=0;i<numbers.length;i++){
        System.out.println();
        for(int j=0;j<numbers[i].length;j++){
            System.out.print(numbers[i][j].num+" ");}}

         double det;
            det=(numbers[0][0].num * numbers[1][1].num)-(numbers[1][0].num * numbers[0][1].num);
    System.out.println();
            System.out.println("The determinant is "+det);
  arrays [][]figures= new arrays[2][2];
  arrays fig1=new arrays((1/det)*(numbers[1][1].num));
  arrays fig2=new arrays((1/det)*(-numbers[1][0].num));
    arrays fig3=new arrays((1/det)*(-numbers[0][1].num));
    arrays fig4=new arrays((1/det)*(numbers[0][0].num));
   figures[0][0]=fig1;
   figures[0][1]=fig2;
   figures[1][0]=fig3;
   figures[1][1]=fig4;
    for(int i=0;i<figures.length;i++){
        System.out.println();
        for(int j=0;j<figures[i].length;j++){
            System.out.print(figures[i][j].num+" ");
        }
    }


}}