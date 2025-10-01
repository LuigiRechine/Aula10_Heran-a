package aula_heranca.atividade01;

public class Principal {

	public static void main(String[] args) {
		// Criando um funcionário
		Funcionario funcionario = new Funcionario ("João", "123.456.789-12", "Ajudante", "Escola", 20000);
		System.out.println("Funcionario:");
		System.out.println("Nome: " + funcionario.getNome());
		System.out.println("CPF: " + funcionario.getCpf());
		System.out.println("Salário: " + funcionario.getSalario());
		System.out.println("Cargo: " + funcionario.getCargo());
		System.out.println("Departamento: " + funcionario.getDepartamento());
		
		// Criando um atendente
		Atendente atendente = new Atendente ("João", "123.456.789-12", "Ajudante", "Escola", 20000, 1000);
		System.out.println("Atendente:");
		System.out.println("Nome: " + atendente.getNome());
		System.out.println("CPF: " + atendente.getCpf());
		System.out.println("Salário: " + atendente.getSalario());
		System.out.println("Cargo: " + atendente.getCargo());
		System.out.println("Departamento: " + atendente.getDepartamento());
		System.out.println("Ajuda de custo: " + atendente.getAjudadeCusto());
		
		// Criando um gerente
		Gerente gerente = new Gerente ("João", "123.456.789-12", "Ajudante", "Escola", "Vale transporte", 20000, 300);
		System.out.println("Gerente:");
		System.out.println("Nome: " + gerente.getNome());
		System.out.println("CPF: " + gerente.getCpf());
		System.out.println("Salário: " + gerente.getSalario());
		System.out.println("Cargo: " + gerente.getCargo());
		System.out.println("Departamento: " + gerente.getDepartamento());
		System.out.println("Beneficios: " + gerente.getBeneficios());
		System.out.println("Premiação: " + gerente.getPremiacao());
	}

}
