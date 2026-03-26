import java.util.Scanner;

public class Payment {
    int daysWorked;
    final int rate=5000;
    String workerName;
    int tpayment;
}class paymentTestDrive {
    public static void main(String[] args) {
        Payment[] workers = new Payment[5];
        Scanner s = new Scanner(System.in);
        for (int i = 0; i < workers.length; i++) {
            workers[i] = new Payment();
            System.out.println("Enter the name of the worker ");
            workers[i].workerName = s.nextLine();
            System.out.println("Enter the number of days worked ");
            workers[i].daysWorked = s.nextInt();
           s.nextLine();
             workers[i].tpayment = workers[i].daysWorked * workers[i].rate;
            System.out.println("The final pay is " +workers[i].tpayment  );


        }
        for(Payment records:workers){
            System.out.println(records.workerName +" gets "+records.tpayment+" every month.");}
    }
}