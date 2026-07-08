package entities;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ContaStreaming {
    protected String nomeUsuario;
    protected String email;

    public ContaStreaming(String nomeUsuario, String email) {
        this.nomeUsuario = nomeUsuario;
        this.email = email;
    }

    public ContaStreaming() {

    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNomeUsuario() {
        return nomeUsuario;
    }

    public void setNomeUsuario(String nomeUsuario) {
        this.nomeUsuario = nomeUsuario;
    }

    @Override
    public String toString() {
        return "ContaStreaming{" +
                "nomeUsuario='" + nomeUsuario + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
    public void inserirConta(Connection conexao, ContaStreaming conta) {
        String sql = "INSERT INTO contas_streaming (Nome_usuario, email) VALUES (?, ?)";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, conta.getNomeUsuario());
            stmt.setString(2, conta.getEmail());

            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                System.out.println("Conta inserida com sucesso!");
            }

        } catch (SQLException e) {
            System.out.println("Erro ao inserir conta no banco de dados: " + e.getMessage());
            e.printStackTrace();
        }
    }
}