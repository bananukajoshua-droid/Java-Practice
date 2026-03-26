public class dogs {
    int size;
    String breed;
   String name;
    void bark(){
        System.out.println("BARK!,BARK!");
    }
}
 class dogsTestDrive{
    public static void main(String []args){
    dogs Frank= new dogs();
    Frank.size=40;
    Frank.bark();
     dogs dog1= new dogs();
      dog1.bark();
      dog1.name = "Mark";
      dogs[] myDogs= new dogs[3];

      myDogs[0]=new dogs();
      myDogs[1]=new dogs();
      myDogs[2]=dog1;
      myDogs[0].name ="JAMES";
      myDogs[1].name ="Jan";

        System.out.println("my last dogs name is " + myDogs[2].name);



 }}
