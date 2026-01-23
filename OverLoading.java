public class OverLoading {
    public static void main(String[] args) {
        Calculator calc = new Calculator();

        System.out.println(calc.add(10,52));
        System.out.println(calc.add(10.3,54));
        System.out.println(calc.add(10,20,64,64,64,63,4,45,4));

    }
}
class Calculator {
    // 1. add() with two int parameters
    int add(int a, int b) {
        return a + b;
    }

    // 2. add() with three int parameters
    
    @SuppressWarnings("unused")
    int add(int a, int b, int c) {
        return a + b + c;
    }

    // 3. add() with double parameters
    double add(double a, double b) {
        return a + b;
    }

    // 4. add() with different order of parameters
    @SuppressWarnings("unused")
    double add(int a, double b) {
        return a + b;
    }


    int add(int...a){
        int sum=0;
        for( int i:a){
            sum+=i; 
        }
        return sum;
    }
}
