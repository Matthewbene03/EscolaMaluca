package application;

import java.util.List;
import java.util.Scanner;

import controller.AlunoController;
import entities.Aluno;
import view.TelaInicial;

public class App {

	public static void main(String[] args) {
		
		// EscolaMaluca - Versão 1.0.0
		
		// Esse pequeno sistema vai servir para colocar em prática todo o conteudo baisco de JAVA e POO. Vamos criar um sistema de CRUD sem SpringBoot e BD
		// Ele vai servir para trabalhar com conceitos de POO, como classes, heranças, interfaces, etc
		// Tratamento de execoes
		// Programacao funcional
		// Listas, set, Map para armazenar as informações
		// Para o usuario acessar e usar o sistema vai ser dados comandos atraves do terminal (console), sendo da propria IDE o cmd.
		
		
		// Vou criar um método chamado Run, que quando iniciar o sistema, vai para a pagina de login pedir as credencias para o usuario
		// Depois, o sistema vai verificar qual o tipo de usuario e monstrar na tela os passos que aquele tipo de usuario pode fazer
		
		Scanner sc = new Scanner(System.in);
		TelaInicial.Run();
		
		AlunoController alunoController = new AlunoController();
		
		alunoController.postAluno(new Aluno(0, "Matheus", "matheus@gmail.com", 'M'));
		
		List<Aluno> lista =  alunoController.getAllAlunos();
		lista.forEach(a -> System.out.println(a));
		
		System.out.println("Finalizado");
		
//		Integer respostaUsuario = sc.nextInt();
//		switch (respostaUsuario) {
//		case 1: {
//			TelaLogin.login();
//			break;
//		}
//		case 2: {
//			TelaLogin.cadastro();
//			break;
//		}
//		case 3: {
//			System.out.println("Saindo do sistema... Até mais!");
//			break;
//		}
//		default:
//			throw new IllegalArgumentException("Unexpected value: " + respostaUsuario);
//		}
	}
}
