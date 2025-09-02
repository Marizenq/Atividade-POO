// Classe abstrata base
public abstract class Funcionario {
protected String nome;
protected String cpf;
protected double salario;
// Construtor
public Funcionario(String nome, String cpf, double salario) {
this.nome = nome;
this.cpf = cpf;
this.salario = salario;
}
// Getters e setters
// ...
// Método abstrato
public abstract double calcularSalarioTotal();
}
// Interface
public interface Bonificavel {
double calcularBonus();
}