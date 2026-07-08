package applications;

import BD.ClassConnection;
import entities.PlanoPadrao;
import entities.PlanoPremium;
import entities.enums.Sistema;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;
public class Program {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Bem vindo ao serviço de contas de streaming");
        System.out.println("Nome: ");
        String nome = sc.nextLine();
        System.out.println("Email: ");
        String email = sc.nextLine();

        char plano;

        do {
            System.out.println(
                    "Digite o plano que deseja" +
                            "\n1- Plano Padrão" +
                            "\n2- Plano Premium"
            );
            plano = sc.next().charAt(0);

            if (plano != '1' && plano != '2') {
                System.out.println(Sistema.PLANO_INVALIDO);
            }

        } while (plano != '1' && plano != '2');

        String tipoPlano = "";

        if (plano == '1') {
            PlanoPadrao padrao = new PlanoPadrao(nome, email);
            System.out.println(padrao.toString());
            tipoPlano = "Padrao";
        }
        else {
            PlanoPremium premium = new PlanoPremium(nome, email);
            System.out.println(premium.toString());
            tipoPlano = "Premium";
        }

        try {
            DriverManager ClassConnection;
            Connection conexao = BD.ClassConnection.getConnection();
            Statement stmt = conexao.createStatement();

            String sql = "insert into conta (Nome_Usuario, email, plano) values ('" + nome + "', '" + email + "', '" + tipoPlano + "')";

            int linhasAfetadas = stmt.executeUpdate(sql);

            if (linhasAfetadas > 0) {
                System.out.println("Conta inserida no banco de dados com sucesso!");
            }

            stmt.close();
            conexao.close();

        } catch (SQLException e) {
            System.out.println("Erro ao salvar a conta no banco: " + e.getMessage());
        }

        sc.close();
    }
}