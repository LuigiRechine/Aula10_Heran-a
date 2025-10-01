package aula_heranca;

public class Principal {

	public static void main(String[] args) {
		// Criando uma pessoa
		Pessoa pessoa = new Pessoa ("João da Silva", "(11) 9999-9999");
		System.out.println("Pessoa:");
		System.out.println("Nome: " + pessoa.getNome());
		System.out.println("Telefone: " + pessoa.getTelefone());
		
		// Criando uma pessoa física
		PessoaFisica pessoaFisica = new PessoaFisica("João da Silva", "(11) 9999-9999", "123.456.789-12","12.345.678-9");
		System.out.println("\nPessoa física:");
		System.out.println("Nome: " + pessoaFisica.getNome());
		System.out.println("Telefone: " + pessoaFisica.getTelefone());
		System.out.println("CPF: " + pessoaFisica.getCpf());
		System.out.println("RG: " + pessoaFisica.getRg());
		
		//Criando uma pessoa jurídica
		PessoaJuridica pessoaJuridica = new PessoaJuridica("João da Silva", "(11) 9999-9999", "15.716.703/0001-98");
		System.out.println("\nPessoa jurídica:");
		System.out.println("Nome: " + pessoaJuridica.getNome());
		System.out.println("Telefone: " + pessoaJuridica.getTelefone());
		System.out.println("CNPJ: " + pessoaJuridica.getCnpj());
	}

}
