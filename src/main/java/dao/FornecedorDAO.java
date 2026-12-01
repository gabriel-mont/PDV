package dao;

import connection.ConnectionFactory;
import model.Fornecedor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FornecedorDAO {
    public List<Fornecedor> listarTodos() throws SQLException {
        String sql = "select idFornecedor, nome, fone, email from fornecedor order by nome";
        List<Fornecedor> Fornecedores = new ArrayList<>();
        try (Connection con = new ConnectionFactory().conectar();
             PreparedStatement comando = con.prepareStatement(sql);
             ResultSet resultado = comando.executeQuery(sql)) {
            while (resultado.next()) {
                Fornecedor fornecedor = new Fornecedor();
                Fornecedor.setIdFornecedor(resultado.getInt("idFornecedor"));
                Fornecedor.setNome(resultado.getString("nome"));
                Fornecedor.setFone(resultado.getString("fone"));
                Fornecedor.setEmail(resultado.getString("email"));
                fornecedor.add(fornecedor);
            }
        }
        return Fornecedores;
    }
    public void adicionar (Fornecedor fornecedor) throws SQLException{
        String sql = "insert into fornecedor (nome, fone, email) values (?, ?, ?)";
        ConnectionFactory fabrica = new ConnectionFactory();
        try (Connection con = fabrica.conectar();
             PreparedStatement comando = con.prepareStatement(sql)) {
            comando.setString(1, fornecedor.getNome());
            comando.setString(2, fornecedor.getFone());
            comando.setString(3, fornecedor.getEmail());
            comando.executeUpdate();
        }{
        }
    }
    public Fornecedor buscarPorNome(String nome) throws SQLException {
        String sql = "select idFornecedor, nome, fone, email from fornecedor where nome like ? order by (nome = ?) desc, idFornecedor limit 1";
        try (Connection con = new ConnectionFactory().conectar();
             PreparedStatement comando = con.prepareStatement(sql)){
            comando.setString(1, "%"+nome+"%");
            comando.setString(2, nome);
            try(ResultSet resultado = comando.executeQuery()){
                if(resultado.next()){
                    Fornecedor fornecedor = new Fornecedor();
                    fornecedor.setIdFornecedor(resultado.getInt("idFornecedor"));
                    fornecedor.setNome(resultado.getString("nome"));
                    fornecedor.setFone(resultado.getString("fone"));

                    return fornecedor;
                }
            }
        }
        return null;
    }

    public boolean editar(Fornecedor fornecedor) throws SQLException{
        String sql = "update fornecedor set nome = ?, fone = ?, email = ? where idFornecedor = ?";
        ConnectionFactory fabrica = new ConnectionFactory();
        try (Connection con = fabrica.conectar();
             PreparedStatement comando = con.prepareStatement(sql)) {
            comando.setString(1, fornecedor.getNome());
            comando.setString(2, fornecedor.getFone());
            comando.setString(3, fornecedor.getEmail());
            comando.setInt(4, fornecedor.getIdFornecedor());
            return comando.executeUpdate() > 0;
        }
    }

    // CRUD Delete ==========================
    public boolean excluir(int IdFornecedor) throws SQLException {
        //comando sql
        String sql = "delete from fornecedor where idFornecedor = ?";
        // Instanciando(criando) o objeto fabrica
        ConnectionFactory fabrica = new ConnectionFactory();
        // Executando JDBC Connection (abrir a conexão com o banco)
        // Executando também JDBC PreparedStatement ( preparar o comando substituindo a "?" Por "idContato" )
        try (Connection con = fabrica.conectar();
             PreparedStatement comando = con.prepareStatement(sql)) {
            // Substituição do "?" Pelo "idContato" que veio do form(view)
            comando.setInt(1, IdFornecedor);
            // executa o comando se valor maior 0 (se existir o idContato)
            return comando.executeUpdate() > 0;
        }
    }
    // Fim CRUD Delete ======================
}
