package funcionario;

public abstract class Funcionarioabs {
   public double salarioBase;

    public Funcionarioabs(double salarioBase) {
        this.salarioBase = salarioBase;
    }

    public abstract double calcularSalarioFinal();
}

