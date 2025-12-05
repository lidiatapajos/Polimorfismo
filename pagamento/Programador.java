package pagamento;

public class Programador extends Funcionario {

    public Programador(String nome, String cpf) {
        super(nome, cpf);
    }

    @Override
    public double calcularSalario() {
        double base = 1500.00;
        return base + (base * 0.20); 
    }
}

