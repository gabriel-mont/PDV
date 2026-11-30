package view;

import connection.ConnectionFactory;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Pdv extends JFrame{
    private JPanel pnlInterface;
    private JButton produtosButton;
    private JPanel pnlMenu;
    private JPanel pnlBodyMenu;
    private JPanel pnlBody;
    private JPanel pnlLateral;
    private JPanel pnlRodape;
    private JButton btnSobre;
    private JLabel lblData;
    private JLabel lblBanco;
    private JLabel lblBullet;

    public Pdv() {
        setSize(1350,720);
        ImageIcon icone = new ImageIcon(getClass().getResource("/pdvIcons/PDV.png"));
        setIconImage(icone.getImage());
        setResizable(false);
        setUndecorated(false);
        setTitle("Pdv");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setContentPane(pnlInterface);
        atualizarData();
        verificarConexao();
        btnSobre.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                sobre();
            }
        });
    }
    private void atualizarData(){
        LocalDate hoje = LocalDate.now();
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        lblData.setText(hoje.format(formato));
    }
    private void verificarConexao(){
        ConnectionFactory conexao = new ConnectionFactory();
        if (conexao.testarConexao() == true){
            lblBanco.setText("Banco Conectado");
            lblBullet.setForeground(Color.green);
        } else {
            lblBanco.setText("Banco Desconectado");
            lblBullet.setForeground(Color.red);
        }
    }
    private void sobre() {
        Sobre sobre = new Sobre();
        sobre.setVisible(true);
    }
}
