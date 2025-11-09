package contatinhos;

public class Contatinho {
	private String nome;
	private Email email;
	private Telefone telefone;
	private String categoria;
	
	public Contatinho (String nome, Email email, Telefone telefone, String categoria) {
		this.nome = nome;
		this.email = email;
		this.telefone = telefone;
		this.categoria = categoria;
	}
	
	public void exibirContato() {
		System.out.println("Nome: " + nome);
		System.out.println("Email: " + email);
		System.out.println("Telefone: " + telefone);
		System.out.println("Categoria: " + categoria);
	}
	
	public String getNome() {
		return nome;
	}
	
	public Email getEmail() {
		return email;
	}
	
	public Telefone getTelefone() {
		return telefone;
	}
	
	public String getCategoria() {
		return categoria;
	}
	
	@Override
    public String toString() {
        // Formato que será exibido na lista
        return "Nome: " + nome + " | Telefone: " + telefone + " | Email: " + email + " | Categoria: " + categoria;
    }
}
