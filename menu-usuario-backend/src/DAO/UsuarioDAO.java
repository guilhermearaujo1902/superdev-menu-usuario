package DAO;

import model.Usuario;
import util.ConnectionFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UsuarioDAO {

    private Connection conn;

    public UsuarioDAO() {
        try {
            this.conn = ConnectionFactory.getConnection();
        } catch (Exception e) {
            System.out.println("Problemas ao abrir conexão na DAO!");
            e.printStackTrace();
        }
    }

    public boolean cadastrar (Usuario usuario) throws Exception {
        PreparedStatement stmt = null;
        String sql = "" +
                "INSERT INTO usuario (nome, email, senha, tentativas, status) " +
                "VALUES (?,?,?,?,?) ";
        try {
            stmt = this.conn.prepareStatement(sql);
            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getEmail());
            stmt.setString(3, usuario.getSenha());
            stmt.setInt(4, 0);
            stmt.setBoolean(5, true);
            stmt.execute();
            return true;
        } catch (SQLException e) {
            throw new Exception(e.getMessage());
        } finally {
             ConnectionFactory.closeConnection(this.conn, stmt, null);
        }
    }

}
