package funcionario;

public class Main {
    public static void main(String[] args) {

        Funcionarioabs dev = new Desenvolvedor(3000.00);
        Funcionarioabs sup = new Suporte(2500.00);

        System.out.println("Salário final do Desenvolvedor: R$ " + dev.calcularSalarioFinal());
        System.out.println("Salário final do Suporte: R$ " + sup.calcularSalarioFinal());
    }
}
