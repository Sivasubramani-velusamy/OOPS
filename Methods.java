public class Methods {
    public static void main(String[] args) {
         Computer musicApp = new Computer();
         // new Computer() is an object
         // musicApp is reference variable.
         musicApp.playMusic();
         musicApp.musicName();
         musicApp.musicSubscriptionAmount();


         Calculator calc = new Calculator();
         calc.add();
         calc.divide(10, 2);
    }
}

class Computer{
    // we will craete some methods here and use it Methods class ..

    // we can also create method in method class and use it inside the same class.

    // for better understanding of oops we created a new class and using it


    public void playMusic(){
        System.out.println("Playing the music");
        System.out.println("this method does not return anything because it void type");
    }
    public String musicName(){
        return "Karoke";
    }
    public int musicSubscriptionAmount(){
        return 99;
    }

}


// new class to understand all types of method

class Calculator{
    
    int a = 10, b=45;
    
     // 1. Without return type & without parameters
    void add() {
        int sum = a + b;
        System.out.println("Addition = " + sum);
    }

    // 2. Without return type & with parameters
   
    @SuppressWarnings("unused")
    void subtract(int x, int y) {
        int result = x - y;
        System.out.println("Subtraction = " + result);
    }

    // 3. With return type & without parameters
    @SuppressWarnings("unused")
    int multiply() {
        int result = a * b;
        return result;
    }

    // 4. With return type & with parameters
    int divide(int x, int y) {
        return x / y;
    }
}