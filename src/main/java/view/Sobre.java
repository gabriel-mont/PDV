package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.URI;

public class Sobre extends JDialog {
    private JPanel contentPane;
    private JButton buttonOK;
    private JPanel pnlBody;
    private JLabel lblGithub;

    public Sobre() {
        setSize( 300, 220);
        ImageIcon icone = new ImageIcon(getClass().getResource("/pdvIcons/PDV.png"));
        setIconImage(icone.getImage());
        setResizable(false);
        setUndecorated(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        setContentPane(contentPane);
        lblGithub.setCursor(new java.awt.Cursor(Cursor.HAND_CURSOR));
        getRootPane().setDefaultButton(buttonOK);
        setModal(true);
        getRootPane().setDefaultButton(buttonOK);

        buttonOK.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                onOK();
            }
        });
        lblGithub.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                acessarGithub("https://www.github.com/gabriel-mont");
            }
        });
    }

    private void onOK() {
        // add your code here
        dispose();
    }
    private void acessarGithub(String url) {
        Desktop desktop = Desktop.getDesktop();
        try {
            URI uri = new URI(url);
            desktop.browse(uri);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
