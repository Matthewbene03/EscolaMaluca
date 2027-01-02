package view;

import java.util.Scanner;

public class TelaInicial {
	public static Integer inicio(Scanner sc) {
		System.out.println("----------   EscolaMaluca   ----------");
		System.out.println("Olá, Bem-vindo ao sistema da nossa escola");
		System.out.println("O que você deseja fazer?");
		System.out.println("1) Login");
		System.out.println("2) Cadastro de usuario");
		System.out.println("0) Sair");		
		System.out.println("----------   EscolaMaluca   ----------");
		
		System.out.print("Sua acao: ");
		Integer respostaUsuario = sc.nextInt();
		return respostaUsuario;
	}
}
