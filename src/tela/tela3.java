package tela;

import controle.controler;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
public class tela3 extends Frame implements ActionListener {
	 private TextField tfData, tfHora, tfDescricao;
	    private Checkbox cbConcluido;
	    private TextArea taLista;
	    private Button btnAdicionar;

	    public tela3(controler controler) {
	        setTitle("To-Do List Simples");
	        setSize(400, 350);
	        setLayout(new FlowLayout());
	        setResizable(false);

	        // Data
	        add(new Label("Data:"));
	        tfData = new TextField(10);
	        add(tfData);

	        // Hora
	        add(new Label("Hora:"));
	        tfHora = new TextField(5);
	        add(tfHora);

	        // Descrição
	        add(new Label("Descrição:"));
	        tfDescricao = new TextField(20);
	        add(tfDescricao);

	        // Concluído
	        cbConcluido = new Checkbox("Concluído");
	        add(cbConcluido);

	        // Botão
	        btnAdicionar = new Button("Adicionar");
	        btnAdicionar.addActionListener(this);
	        add(btnAdicionar);

	        // Lista de tarefas
	        taLista = new TextArea(10, 40);
	        taLista.setEditable(false);
	        add(taLista);

	        // Fechar janela corretamente
	        addWindowListener(new WindowAdapter() {
	            public void windowClosing(WindowEvent we) {
	                dispose();
	            }
	        });

	        setVisible(true);
	    }

	    public void actionPerformed(ActionEvent e) {
	        String data = tfData.getText();
	        String hora = tfHora.getText();
	        String descricao = tfDescricao.getText();
	        boolean concluido = cbConcluido.getState();

	        if (!data.isEmpty() && !hora.isEmpty() && !descricao.isEmpty()) {
	            String tarefa = String.format("%s %s - %s [%s]",
	                    data, hora, descricao, (concluido ? "Concluído" : "Pendente"));

	            taLista.append(tarefa + "\n");

	            // Limpa os campos
	            tfData.setText("");
	            tfHora.setText("");
	            tfDescricao.setText("");
	            cbConcluido.setState(false);
	        } else {
	            taLista.append("⚠ Preencha todos os campos!\n");
	        }
	    }
	

}
