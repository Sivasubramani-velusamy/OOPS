public class Static {
    public static void main(String[] args) {
        Mobile m = new Mobile();
        m.brand= "OPPO";
        m.price=10000;
        

        Mobile m1 = new Mobile();
        m1.brand= "Vivo";
        m1.price=10000;
        Mobile.os="Android";
      //  m1.os= "ios"; // works but always call any static field with their class name
        m.show();
        m1.show();
        
    }
}

class Mobile{
    String brand;
    int price;

    static String os ;
public void show(){
            System.out.println(brand + ": " + price + ": "+ os);
        }


}
