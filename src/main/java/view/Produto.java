package view;

import javax.swing.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Produto extends JFrame{
    private JPanel pnlInterface;
    private JTextField txtID;
    private JTextField txtBarcode;
    private JTextField txtProduto;
    private JButton btnBuscar;
    private JTextField txtCategoria;
    private JComboBox boxFornecedor;
    private JTextField txtCusto;
    private JTextField txtPreco;
    private JTextField txtIDFornecedor;
    private JTextField txtQuantidade;
    private JTextField txtEstoqueMinimo;
    private JButton btnAdicionarProduto;
    private JButton btnEditarProduto;
    private JButton btnExcluirProduto;
    private JButton btnGerarRelatorio;

    public Produto() {
        setSize(1000,340);
        ImageIcon icone = new ImageIcon(getClass().getResource("/pdvIcons/PDV.png"));
        setIconImage(icone.getImage());
        setResizable(false);
        setUndecorated(false);
        setTitle("Produto");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setContentPane(pnlInterface);
    }
}
