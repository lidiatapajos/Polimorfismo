package calculadora;

public class Main {
    public static void main(String[] args) {

        Calculadora calc = new Calculadora();

        int somaInt2 = calc.somar(10, 5);
        int somaInt3 = calc.somar(1, 2, 3);
        double somaDouble = calc.somar(2.5, 3.7);

        System.out.println("Somar 2 ints: " + somaInt2);
        System.out.println("Somar 3 ints: " + somaInt3);
        System.out.println("Somar 2 doubles: " + somaDouble);
    }
}

