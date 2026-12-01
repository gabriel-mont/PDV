package view;

import service.RelatorioService;
import controller.FornecedorController;

import javax.swing.*;
import javax.swing.text.*;
import java.awt.*;

public class TelaFornecedor extends JDialog{
    private JPanel pnlInterface;
    private JTextField txtIDFornecedor;
    private JTextField txtNome;
    private JTextField txtEmail;
    private JFormattedTextField txtFone;
    private JButton btnWhatsapp;
    private JButton btnAdicionar;
    private JButton btnEditar;
    private JButton btnExcluir;
    private JButton btnRelatorio;
    private JButton btnBuscar;
    private JButton btnLimpar;

    private final FornecedorController fornecedorController = new FornecedorController();
    private final RelatorioService relatorioService = new RelatorioService();
    private static class LimiteCaracteres extends DocumentFilter {

        private final int limite;

        public LimiteCaracteres(int limite) {
            this.limite = limite;
        }

        @Override
        public void insertString(FilterBypass fb, int offset,
                                 String texto, AttributeSet atributos)
                throws BadLocationException {

            replace(fb, offset, 0, texto, atributos);
        }

        @Override
        public void replace(FilterBypass fb, int offset, int tamanho,
                            String texto, AttributeSet atributos)
                throws BadLocationException {

            if (texto == null) {
                texto = "";
            }

            int tamanhoAtual = fb.getDocument().getLength();

            int novoTamanho = tamanhoAtual - tamanho + texto.length();

            if (novoTamanho <= limite) {
                fb.replace(offset, tamanho, texto, atributos);
            }
        }
    }

    public TelaFornecedor(){
        setSize(640, 480);
        ImageIcon icone = new ImageIcon(getClass().getResource("/icons/favicon.png"));
        setIconImage(icone.getImage());
        setResizable(false);
        setUndecorated(false);
        getRootPane().setDefaultButton(btnBuscar);
        btnWhatsapp.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}
