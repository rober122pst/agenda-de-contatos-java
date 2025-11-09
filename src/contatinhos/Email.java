package contatinhos;

public class Email {
	private final String endereco;
	
	public Email (String endereco) {
		if (!isEmailValido(endereco)) {
			throw new IllegalArgumentException("Endereço de e-mail inválido: " + endereco);
		}
		this.endereco = endereco;
	}
	
    private boolean isEmailValido(String email) {
        return email != null && email.matches("^[\\w._%+-]+@[\\w.-]+\\.[a-zA-Z]{2,}$");
    }
    
    public String getEndereco() {
        return endereco;
    }

    @Override
    public String toString() {
        return endereco;
    }
}
