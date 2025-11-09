package contatinhos;

import java.util.ArrayList;

import javax.swing.JFileChooser;

public class Agenda {	
	public void addContatinho(String nome, Email email, Telefone telefone, String categoria, ArrayList<Contatinho> listaDeContatos) {
		listaDeContatos.add(new Contatinho(nome, email, telefone, categoria));
	}
	
	public void ordenarLista(ArrayList<Contatinho> contatinhos) {
		contatinhos.sort((c1, c2) -> c1.getNome().compareToIgnoreCase(c2.getNome()));
	}
	
	
	public void mostrarContatos(ArrayList<Contatinho> contatosParaListar, StringBuilder sb) {
		// Usa um StringBuilder para eficiência		
        
        for (Contatinho contato : contatosParaListar) {
            sb.append(contato.toString()).append("\n");
            sb.append("---\n");
        }
	}
}
