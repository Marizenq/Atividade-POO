public class Estagiario extends Funcionario implements Bonificavel {
private String instituicaoEnsino;
private int horasEstagio;
public Estagiario(String nome, String cpf, double salario,
String instituicaoEnsino, int horasEstagio) {
super(nome, cpf, salario);
this.instituicaoEnsino = instituicaoEnsino;
this.horasEstagio = horasEstagio;
}
@Override
public double calcularSalarioTotal() {
// O salário total do estagiário é o salário base + bonus
return salario + calcularBonus();
}
@Override
public double calcularBonus() {
// Bônus do estagiário: 5% do salário + 10 por hora de estágio
return salario * 0.05 + horasEstagio * 10;
}
// Método específico da classe Estagiario
public void registrarHoras(int horas) {
this.horasEstagio += horas;
System.out.println("Estagiário " + nome + " registrou " + horas + " horas.");
}
}