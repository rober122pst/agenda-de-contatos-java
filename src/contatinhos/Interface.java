package contatinhos;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Interface extends JFrame {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private Agenda agenda = new Agenda();
	
	private ArrayList<Contatinho> listaDeContatos = new ArrayList<>();	
	private static final String NOME_CONTATOS_FILE = "contatos.txt";
	private File arquivoContatos;
	// --- Componentes da View (GUI) ---
    private JTextField txtNome;
    private JTextField txtTelefone;
    private JTextField txtEmail;
    private JTextField txtCategoria;
    private JTextField txtPesquisar;
    private JButton btnSalvar;
    private JButton btnListar;
    private JButton btnPesquisar;
    private JTextArea areaListaContatos;
    
    public Interface() {
        // 1. Configuração da Janela Principal (JFrame)
        setTitle("Agenda de Contatos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10)); // Layout principal
        
        // Inicializa a lista de contatos
        listaDeContatos = new ArrayList<>();
        
        arquivoContatos = new File(NOME_CONTATOS_FILE);
        
        carregarContatosDoArquivo();

        // 2. Criação dos Painéis
        JPanel painelFormulario = criarPainelFormulario();
        JPanel painelLista = criarPainelLista();

        // 3. Adiciona os painéis à janela
        add(painelFormulario, BorderLayout.NORTH);
        add(painelLista, BorderLayout.CENTER);

        // 4. Adiciona os ActionListeners (Controladores)
        adicionarListeners();

        // 5. Finaliza a configuração da janela
        pack(); // Ajusta o tamanho da janela aos componentes
        setLocationRelativeTo(null); // Centraliza na tela
        setVisible(true);
        
        listarContatos(listaDeContatos);
    }
    
    private JPanel criarPainelFormulario() {
        JPanel painel = new JPanel(new BorderLayout(5, 5));
        painel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Painel para os campos de texto (Nome, Telefone, Email, Categoria, Pesquisar)
        JPanel painelCampos = new JPanel(new GridLayout(5, 2, 5, 5));
        
        txtNome = new JTextField(20);
        txtTelefone = new JTextField(20);
        txtEmail = new JTextField(20);
        txtCategoria = new JTextField(20);
        txtPesquisar = new JTextField(20);

        painelCampos.add(new JLabel("Nome:"));
        painelCampos.add(txtNome);
        painelCampos.add(new JLabel("Telefone:"));
        painelCampos.add(txtTelefone);
        painelCampos.add(new JLabel("Email:"));
        painelCampos.add(txtEmail);
        painelCampos.add(new JLabel("Categoria:"));
        painelCampos.add(txtCategoria);
        painelCampos.add(new JLabel("Pesquisar por Nome:"));
        painelCampos.add(txtPesquisar);
        
        // Painel para os botões
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        btnSalvar = new JButton("Salvar Contato");
        btnListar = new JButton("Listar Todos");
        btnPesquisar = new JButton("Pesquisar");

        painelBotoes.add(btnSalvar);
        painelBotoes.add(btnListar);
        painelBotoes.add(btnPesquisar);

        // Adiciona os sub-painéis ao painel principal do formulário
        painel.add(painelCampos, BorderLayout.CENTER);
        painel.add(painelBotoes, BorderLayout.SOUTH);

        return painel;
    }

    /**
     * Cria o painel central que exibe a lista de contatos.
     */
    private JPanel criarPainelLista() {
        JPanel painel = new JPanel(new BorderLayout());
        painel.setBorder(BorderFactory.createTitledBorder("Contatos Salvos"));
        
        areaListaContatos = new JTextArea(15, 40); // 15 linhas, 40 colunas
        areaListaContatos.setEditable(false); // Impede que o usuário digite na área
        
        // Adiciona uma barra de rolagem ao JTextArea
        JScrollPane scrollPane = new JScrollPane(areaListaContatos);
        
        painel.add(scrollPane, BorderLayout.CENTER);
        return painel;
    }
    
    private void adicionarListeners() {
        // Ação para o botão SALVAR
        btnSalvar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	salvarContato();
            }
        });

        // Ação para o botão LISTAR TODOS
        btnListar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                listarContatos(listaDeContatos); // Lista todos
            }
        });

        // Ação para o botão PESQUISAR
        btnPesquisar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pesquisarContatos();
            }
        });
    }
    
    private void salvarContato() {
        String nome = txtNome.getText().trim();
        Telefone telefone;
        Email email;
        String categoria = txtCategoria.getText().trim();
        
        try {        	
        	telefone = new Telefone(txtTelefone.getText().trim());
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, 
                e.getMessage() + ". Precisa conter DDD.", 
                "Erro de Validação", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        try {        	
        	email = new Email(txtEmail.getText().trim());
        } catch (IllegalArgumentException e) {
        	JOptionPane.showMessageDialog(this, 
                e.getMessage(), 
                "Erro de Validação", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
       
        // Validação simples
        if (nome.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "O campo 'Nome' é obrigatório.", 
                "Erro de Validação", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (telefone.toString().isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "O campo 'Telefone' é obrigatório.", 
                "Erro de Validação", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (email.toString().isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "O campo 'Email' é obrigatório.", 
                "Erro de Validação", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (categoria.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "O campo 'Categoria' é obrigatório.", 
                "Erro de Validação", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Cria e adiciona o contato
        agenda.addContatinho(nome, email, telefone, categoria, listaDeContatos);

        salvarListaNoArquivo();
        
        JOptionPane.showMessageDialog(this, 
            "Contato salvo com sucesso!", 
            "Sucesso", 
            JOptionPane.INFORMATION_MESSAGE);

        // Limpa os campos após salvar
        limparCamposFormulario();
        
        // Atualiza a lista para mostrar o novo contato
        agenda.ordenarLista(listaDeContatos);
        listarContatos(listaDeContatos);
    }

    /**
     * Atualiza o JTextArea com a lista de contatos fornecida.
     */
    private void listarContatos(ArrayList<Contatinho> contatosParaListar) {
        areaListaContatos.setText(""); // Limpa a área de texto

        if (contatosParaListar.isEmpty()) {
            areaListaContatos.setText("Nenhum contato cadastrado.");
            return;
        }
        
        StringBuilder sb = new StringBuilder();
        agenda.mostrarContatos(contatosParaListar, sb);
        
        areaListaContatos.setText(sb.toString());
        areaListaContatos.setCaretPosition(0);
    }

    private void pesquisarContatos() {
        String termoPesquisa = txtPesquisar.getText().trim().toLowerCase();
        
        if (termoPesquisa.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Digite um nome para pesquisar.", 
                "Pesquisa Vazia", 
                JOptionPane.WARNING_MESSAGE);
            listarContatos(listaDeContatos); // Mostra todos se a pesquisa for limpa
            return;
        }

        // Cria uma lista de resultados
        ArrayList<Contatinho> resultados = new ArrayList<>();
        for (Contatinho contato : listaDeContatos) {
            if (contato.getNome().toLowerCase().contains(termoPesquisa)) {
                resultados.add(contato);
            }
        }

        // Atualiza a área de texto com os resultados
        if (resultados.isEmpty()) {
            areaListaContatos.setText("Nenhum contato encontrado para: " + termoPesquisa);
        } else {
            listarContatos(resultados);
        }
    }

    private void limparCamposFormulario() {
        txtNome.setText("");
        txtTelefone.setText("");
        txtEmail.setText("");
        txtCategoria.setText("");
    }
    
    private void salvarListaNoArquivo() {
        // Usa try-with-resources para garantir que o writer seja fechado
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(arquivoContatos))) {
            agenda.ordenarLista(listaDeContatos);
            for (Contatinho contato : listaDeContatos) {
                // Cria a linha no formato solicitado
                String linha = contato.getNome() + "#" +
                               contato.getTelefone() + "#" +
                               contato.getEmail() + "#" +
                               contato.getCategoria();
                
                writer.write(linha);
                writer.newLine(); // Adiciona uma quebra de linha
            }
            
            // Opcional: log no console para sabermos que funcionou
            System.out.println("Contatos salvos automaticamente em: " + arquivoContatos.getAbsolutePath());

        } catch (IOException e) {
            // Se der erro, exibe um pop-up
            JOptionPane.showMessageDialog(this,
                    "Erro ao salvar o arquivo automaticamente: " + e.getMessage(),
                    "Erro de E/S",
                    JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    private void carregarContatosDoArquivo() {
        // Se o arquivo não existe, não faz nada
        if (!arquivoContatos.exists()) {
            return; 
        }

        // Usa try-with-resources para garantir que o reader seja fechado
        try (BufferedReader reader = new BufferedReader(new FileReader(arquivoContatos))) {
            String linha;
            // Lê linha por linha
            while ((linha = reader.readLine()) != null) {
                // Divide a linha pelo caractere #
                String[] partes = linha.split("#");
                
                // Validação simples do formato (deve ter pelo menos 3 partes)
                if (partes.length >= 4) {
                    String nome = partes[0];
                    Telefone telefone = new Telefone(partes[1]);
                    Email email = new Email(partes[2]);
                    String categoria = partes[3];
                    
                    // Adiciona o contato lido na lista em memória
                    listaDeContatos.add(new Contatinho(nome, email, telefone, categoria));
                } else {
                    System.err.println("Linha mal formatada no arquivo (ignorada): " + linha);
                }
            }
        } catch (FileNotFoundException e) {
            // Isso não deve acontecer por causa do check .exists()
            System.out.println("Arquivo de contatos não encontrado (será criado no primeiro salvamento).");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this,
                    "Erro ao carregar contatos do arquivo: " + e.getMessage(),
                    "Erro de E/S",
                    JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
}

