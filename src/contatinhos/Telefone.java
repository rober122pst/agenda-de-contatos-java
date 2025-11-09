package contatinhos;

public class Telefone {
    private final String numero;

    public Telefone(String numero) {
        if (!isTelefoneValido(numero)) {
            throw new IllegalArgumentException("Número de telefone inválido: " + numero);
        }
        this.numero = normalizar(numero);
    }

    private boolean isTelefoneValido(String numero) {
        // Aceita formatos tipo: 81999998888, (81)99999-8888, +5581999998888
        return numero != null && numero.matches("^\\+?\\d{0,3}?\\s?\\(?\\d{2}\\)?\\s?\\d{4,5}-?\\d{4}$");
    }
    
    private String normalizar(String numero) {
        // remove tudo que não for número
        numero = numero.replaceAll("\\D", "");

        // se começar com 55, beleza; se não, adiciona
        if (!numero.startsWith("55")) {
            numero = "55" + numero;
        }

        return "+" + numero;
    }

    public String getNumero() {
        return numero;
    }

    @Override
    public String toString() {
        return numero;
    }
}
