package controller;
import model.Fornecedor;
import dao.FornecedorDAO;

import java.sql.SQLException;

public class FornecedorController {
    private final FornecedorDAO fornecedorDAO = new FornecedorDAO();

    public void adicionar(Fornecedor fornecedor) throws SQLException{
        validarFornecedor(fornecedor);
        fornecedorDAO.adicionar(fornecedor);
        if(fornecedor.getFone() == null || !fornecedor.getFone().matches("\\(\\d{2}\\) \\d{5]--\\d{4}")){
            throw new IllegalArgumentException("Informe o telefone completo.");
        };
    }

    public Fornecedor buscarporNome(String nome) throws SQLException {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o nome para a busca.");
        }
        return fornecedorDAO.buscarPorNome(nome.trim());
    }

    public boolean editar(Fornecedor fornecedor) throws SQLException{
        if(fornecedor.getIdFornecedor()<=0){
            throw new IllegalArgumentException("Busque um contato antes de editar.");
        }
        validarFornecedor(fornecedor);
        return fornecedorDAO.editar(fornecedor);
    }

    private void validarFornecedor(Fornecedor fornecedor){
        if(fornecedor.getNome()==null||fornecedor.getNome().trim().isEmpty()){
            throw new IllegalArgumentException("Informe o nome do contato.");
        }

        fornecedor.setNome(fornecedor.getNome().trim());

    }
    // CRUD Delete ==================
    public boolean excluir(int idFornecedor) throws SQLException {
        // se o usuário não buscou antes o contato e não tem o idContato
        if (idFornecedor <= 0 ) {
            throw new IllegalArgumentException("Busque um contato antes de excluir");
        }
        return fornecedorDAO.excluir(idFornecedor);
    }
    // Fim CRUD Delete ==============
}
