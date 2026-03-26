public class overloadedMethods {
    public static void main(String []args){
  String pizza= bakePizza("flatbread","mozzarella");
        System.out.println(pizza);
    }
    static String bakePizza(String bread){
        return bread + "pizza";
    }static String bakePizza(String bread,String cheese){
        return cheese +" "+bread +" "+"pizza";
    }
}
