package pagamento;

public class Main {
    public static void main(String[] args) {

        Funcionario[] listaDePagamento = new Funcionario[3];

        listaDePagamento[0] = new Gerente("Ana", "111.111.111-11");
        listaDePagamento[1] = new Programador("Carlos", "222.222.222-22");
        listaDePagamento[2] = new Programador("João", "333.333.333-33");

        for (Funcionario f : listaDePagamento) {
            System.out.println(f.nome + " - Salário: R$ " + f.calcularSalario());
        }
    }
}

