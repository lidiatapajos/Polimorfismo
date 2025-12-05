package pagamento;

public class Funcionario {
   public String nome;
   public String cpf;

    public Funcionario(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }

    public double calcularSalario() {
        return 1500.00; 
    }
}

