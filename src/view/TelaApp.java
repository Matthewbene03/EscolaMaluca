package view;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Scanner;

import dados.BDLocal;
import entities.AuthUsuarios;
import entities.enums.TipoUsuario;

public class TelaApp {

	private static AuthUsuarios authLogado = null;

	public static void run() {
		popularUsuarios();
		Scanner sc = new Scanner(System.in);

		Integer respostaUsuario = TelaInicial.inicio(sc);
		switch (respostaUsuario) {
		case 1: {
			authLogado = TelaLogin.login(sc);
			acaoUsuario(sc);
			break;
		}
		case 2: {
			authLogado = TelaLogin.cadastro(sc);
			System.out.println("Cadastro Realizado!");
			acaoUsuario(sc);
			break;
		}
		case 0: {
			System.out.println("Saindo do sistema... Até mais!");
			break;
		}
		default:
			throw new IllegalArgumentException("Unexpected value: " + respostaUsuario);
		}
		sc.close();
	}

	private static void acaoUsuario(Scanner sc) {
		if (authLogado.getTipoUsuario().equals(TipoUsuario.ADMIN)) {
			TelaAdmin.acaoAdmin(sc);
		} else if (authLogado.getTipoUsuario().equals(TipoUsuario.DOCENTE)) {
			TelaDocente.acaoDocente();
		} else if (authLogado.getTipoUsuario().equals(TipoUsuario.ALUNO)) {
			TelaAluno.acaoAluno();
		}
	}

	private static void popularUsuarios() {
		String path = "C:\\Users\\mathe\\OneDrive\\Documentos\\CEFET\\udemy\\escolaMalucaPOO\\usuarios.csv";
		try (BufferedReader br = new BufferedReader(new FileReader(path))) {
			String line = br.readLine();

			while (line != null) {
				String[] fields = line.split(",");
				String login = fields[0];
				String senha = fields[1];
				TipoUsuario tipoUsuario = TipoUsuario.valueOf(fields[2]);
				BDLocal.getAuthUsuarios().add(new AuthUsuarios(login, senha, tipoUsuario));
				line = br.readLine();
			}
		} catch (Exception e) {
			System.out.println("Error: " + e.getMessage());
		}
	}

	public static AuthUsuarios getAuthLogado() {
		return authLogado;
	}
}
