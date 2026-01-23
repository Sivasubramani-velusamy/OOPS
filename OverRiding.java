public class OverRiding {
    public static void main(String[] args) {

        Calculator calc = new AdvancedCalculator(); // Parent reference, child object

        System.out.println(calc.add(10, 52));
    }
}

// Parent class
class Calculator {

    int add(int a, int b) {
        return a + b;
    }
}

// Child class
class AdvancedCalculator extends Calculator {

    // Overriding the add() method
    @Override
    int add(int a, int b) {
        return a + b + 10; // different implementation
    }
}
