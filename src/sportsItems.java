public class sportsItems {
    String name;
    sportsItems(String name){
        this.name=name;
    }
}
  class sportsItemsTestDrive{
    public static void main(String[] args) {


    sportsItems[] storage = new sportsItems[3];
    sportsItems item1 = new sportsItems("footballs");
    sportsItems item2 = new sportsItems("basketballs");
    sportsItems item3 = new sportsItems("nets");

    storage[0]=item1;
        storage[1]=item2;
        storage[2]=item3;
        System.out.println(storage[1].name);
}}