package service;

import dao.FornecedorDAO;
import model.Fornecedor;
import org.openpdf.text.Document;
import org.openpdf.text.Element;
import org.openpdf.text.Font;
import org.openpdf.text.Paragraph;
import org.openpdf.text.pdf.PdfPTable;
import org.openpdf.text.pdf.PdfWriter;

import java.awt.*;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class RelatorioService {
    private final FornecedorDAO FornecedorDAO = new FornecedorDAO();


    public void gerarRelatorioContatos()
            throws SQLException, IOException, DocumentException {

        // Buscar os contatos cadastrados
        List<Fornecedor> fornecedores = FornecedorDAO.listarTodos();

        // Criar a pasta de relatórios
        File pasta = new File(
                System.getProperty("user.home"),
                "PDV/relatorios"
        );

        if (!pasta.exists()) {
            pasta.mkdirs();
        }

        // Definir o arquivo PDF
        File arquivo = new File(pasta, "relatorio_fornecedores.pdf");

        // Criar o documento
        Document documento = new Document();

        try {
            PdfWriter.getInstance(
                    documento,
                    new FileOutputStream(arquivo)
            );

            documento.open();

            // Título
            Font fonteTitulo = new Font(
                    Font.HELVETICA, 18, Font.BOLD
            );

            Paragraph titulo = new Paragraph(
                    "RELATÓRIO DE FORNECEDORES", fonteTitulo
            );

            titulo.setAlignment(Element.ALIGN_CENTER);
            documento.add(titulo);

            // Data e hora
            DateTimeFormatter formato =
                    DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

            String dataHora =
                    LocalDateTime.now().format(formato);

            Paragraph data = new Paragraph(
                    "Data de emissão: " + dataHora
            );

            data.setAlignment(Element.ALIGN_CENTER);
            documento.add(data);

            documento.add(new Paragraph(" "));

            // Tabela
            PdfPTable tabela = new PdfPTable(3);

            tabela.setWidths(new float[]{1.0f, 3.0f, 2.0f});
            tabela.setWidthPercentage(100);

            tabela.addCell("ID");
            tabela.addCell("Nome");
            tabela.addCell("Telefone");

            for (Fornecedor fornecedor : fornecedores) {
                tabela.addCell(String.valueOf(fornecedor.getIdFornecedor()));
                tabela.addCell(fornecedor.getNome());
                tabela.addCell(fornecedor.getFone());
            }

            documento.add(tabela);

            documento.add(new Paragraph(" "));

            // Total de contatos
            Font fonteTotal = new Font(
                    Font.HELVETICA, 10, Font.BOLD
            );

            Paragraph total = new Paragraph(
                    "Total de fornecedores: " + fornecedores.size(),
                    fonteTotal
            );

            total.setAlignment(Element.ALIGN_RIGHT);
            documento.add(total);

        } finally {
            if (documento.isOpen()) {
                documento.close();
            }
        }

        // Abrir o PDF no programa padrão
        if (Desktop.isDesktopSupported()
                && Desktop.getDesktop().isSupported(Desktop.Action.OPEN)) {

            Desktop.getDesktop().open(arquivo);
        }
    }
}
