 class Person {
    public String name;
    public int age;
    static int num;
    public void printdetails(){
        System.out.println("Name= "+ this.name);
        System.out.println("Age=" + this.age);

    }}
class Student extends Person{
    public String Regno;
    public void printRegno(){
        System.out.println("RegNo "+ Regno);
    }
}
 public class Main{
public static void main(String[] args){
    Student s=new Student();
    s.name="Jacob";
    s.age=19;
    s.Regno="26/U/0657";
    s.printdetails();
    s.printRegno();
    Person.num=3;

     }
  }

