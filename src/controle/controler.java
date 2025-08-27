package controle;
import tela.Splash;
import tela.tela2;
import tela.tela3;

import java.awt.*;

public class controler extends Frame {

    private Frame telaAtual;

    public controler() {
        mostrarSplash();


    }

    /* ===== Navegação ===== */

    public void mostrarSplash() {
        trocarTela(new Splash(this));
    }

    public void mostrarLogin() {
        trocarTela(new tela2(this));
    }

    public void mostrarTodo() {
        trocarTela(new tela3(this));
    }

    public void sair() {
        if (telaAtual != null) {
            telaAtual.dispose();
        }
        System.exit(0);
    }

    /* ===== Callbacks ===== */

    public void onSplashConcluida() {
        mostrarLogin();
    }

    public void onLoginOk(String usuario, String senha) {
        if (usuario != null && !usuario.trim().isEmpty()
                && senha != null && !senha.trim().isEmpty()) {
            mostrarTodo();
        } else {
            System.out.println("Usuário ou senha inválidos!");
        }
    }

    public void onLoginCancelar() {
        sair();
    }

    /* ===== Utilitário ===== */

    private void trocarTela(Frame proxima) {
        if (telaAtual != null) {
            telaAtual.dispose();
        }
        telaAtual = proxima;
        telaAtual.setVisible(true);
    }
}