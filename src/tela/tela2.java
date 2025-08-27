package tela;

import controle.controler;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
public class tela2 extends Frame {
	Label usuario, senha;
	TextField te1, te2;
    Button ok, cancelar;
    
    public tela2(controler controler) {
    	
    	setTitle("tela 2");
    	setResizable(false);
    	setSize(500, 300);
    	setLocation(100,100);
    	setLayout(null);
    	setVisible(true);
    	
    	
    	usuario = new Label("Usuario");
    	usuario.setLocation(30,50);
    	usuario.setSize(100,50);
    	
    	add(usuario);
    	
    	senha = new Label("Senha");
    	senha.setLocation(30,100);
    	senha.setSize(110,55);
  
    	add(senha);
    	
    	ok = new Button("OK");
    	ok.setLocation(30, 240);
    	ok.setSize(100,40);
		ok.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controler.onLoginOk(te1.getText(), te2.getText());
			}
		});
    	add(ok);
    	
    	cancelar = new Button("Cancelar");
    	cancelar.setLocation(370,240);
    	cancelar.setSize(100,40);
		cancelar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controler.onLoginCancelar();
			}
		});
    	
    	add(cancelar);	
    	
    	te1 = new TextField("");
    	te1.setSize(200,30);
    	te1.setLocation(150,60);
    	
    	te2 = new TextField("");
    	te2.setSize(200,30);
    	te2.setLocation(150, 115);
    	add(te1);
    	add(te2);
    	
    	
    	
    	
    	
    	addWindowListener(new WindowAdapter(){
    		 public void windowClosing(WindowEvent we) {
    			System.exit(0);
    		}
    	});
    }



}
