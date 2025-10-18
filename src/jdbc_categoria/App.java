package jdbc_categoria;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class App {
	static final String URL = "jdbc:mysql://localhost:3306/categoria";
	static final String USERNAME = "root";
	static final String PASSWORD = "Pablo1764@";
	static Scanner scanner = new Scanner(System.in);

	public static void main(String[] args) throws SQLException {

		while (true) {
			System.out.println("1- Adicionar uma categoria");
			System.out.println("2- Visualizar categoria");
			System.out.println("3- Atualizar categoria");
			System.out.println("4- Deletar categoria");
			System.out.println("5- Sair");
			
			System.out.print("Escolha uma opcao: ");
			int opcao = scanner.nextInt();
			
			switch (opcao) {
			case 1:
				adiocionarCategoria();
				break;
			case 2:
				visualizarCategoria();
				break;
			case 3:
				alterarCategoria();
				break;
			case 4:
				deletarCategoria();
				break;
			case 5:
				System.out.println("Saindo...");
				System.exit(0);
			default:
				System.out.println("Opcao invalida, selecione uma opcao");
			}
		}
	}

	private static void deletarCategoria() throws SQLException {
		System.out.print("Qual é o id da categoria: ");
		int id = scanner.nextInt();
		
		// Query
		String sql = "DELETE from categoria WHERE id=?";
		
		// Conexao
		Connection connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
		PreparedStatement preparedStatement = connection.prepareStatement(sql);
		preparedStatement.setInt(1, id);
		
		// Executar
		int rows = preparedStatement.executeUpdate();
		
		if (rows > 0) {
			System.out.println("Categoria excluido com sucesso");
		} else {
			System.out.println("Categoria nao excluido com sucesso.");
		}
		System.out.println();
	}

	private static void alterarCategoria() throws SQLException {
		System.out.print("Selecione o id: ");
		int id = scanner.nextInt();
		System.out.print("Coloque um novo nome: ");
		String nome = scanner.next();
		System.out.print("Altere o tier: ");
		String tier = scanner.next();
		
		// Query
		String sql = "UPDATE categoria SET nome=?, tier=? WHERE id=?";
		
		// Conexao
		Connection connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
		PreparedStatement ps = connection.prepareStatement(sql);
		ps.setString(1, nome);
		ps.setString(2, tier);
		ps.setInt(3, id);
		int rows = ps.executeUpdate();
		
		if (rows > 0) {
			System.out.println("Categoria atualizado com sucesso");
		} else {
			System.out.println("Categoria nao encontrado");
		}
		
		ps.close();
		connection.close();
		System.out.println();
	}

	private static void visualizarCategoria() throws SQLException {
		// Query
		String sql = "SELECT * FROM categoria";
		
		// Conexao
		Connection connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
		Statement st = connection.createStatement();
		
		// Execucao
		ResultSet rs = st.executeQuery(sql);
		while (rs.next()) {
			System.out.println(rs.getInt("id") + " " + rs.getString("nome") + " " + rs.getInt("tier"));
		}
		connection.close();
		System.out.println();
	}

	private static void adiocionarCategoria() throws SQLException {
		// Passar valores
		System.out.print("Insira o nome: ");
		String nome = scanner.nextLine();
		scanner.next();
		System.out.print("Insira o tier: ");
		int tier = scanner.nextInt();
		
		// Consulta SQL
		String sql = "INSERT INTO categoria (nome, tier) " + "VALUES(?,?)";
		
		// Conexao com DB
		Connection connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
		PreparedStatement preparedStatement = connection.prepareStatement(sql);
		preparedStatement.setString(1, nome);
		preparedStatement.setInt(2, tier);
		
		// Executar a conexao
		int execute = preparedStatement.executeUpdate();
		if (execute > 0) {
			System.out.println("Adicionado com sucesso");
		} else {
			System.out.println("Falha ao adicionar");
		}
		
		preparedStatement.close();
		connection.close();
		System.out.println();
	}
}
