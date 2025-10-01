package aula_heranca.atividade01;

public class Atendente extends Funcionario{
	private double ajudadeCusto;
	
	public Atendente(String nome, String cpf, String cargo, String departamento, double salario, double ajudadeCusto) {
		super(nome, cpf, cargo, departamento, salario);
		this.ajudadeCusto = ajudadeCusto;
	}
	
	public double getAjudadeCusto() {
		return ajudadeCusto;
	}
	public void setAjudadeCusto(double ajudadeCusto) {
		this.ajudadeCusto = ajudadeCusto;
	}
}
