public class Gerente extends Funcionario implements Bonificavel {
private int numeroSubordinados;
public Gerente(String nome, String cpf, double salario, int numeroSubordinados) {
super(nome, cpf, salario); // Chama o construtor da superclasse
this.numeroSubordinados = numeroSubordinados;
}
@Override
public double calcularSalarioTotal() {
// O salário total do gerente é o salário base + bonus
return salario + calcularBonus();
}
@Override
public double calcularBonus() {
// Bônus do gerente: 20% do salário + 100 por subordinado
return salario * 0.2 + numeroSubordinados * 100;
}
// Método específico da classe Gerente
public void atribuirTarefa(String tarefa) {
System.out.println("Gerente " + nome + " atribuindo tarefa: " + tarefa);
}
}