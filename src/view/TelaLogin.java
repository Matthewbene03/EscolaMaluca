package view;

import java.util.Scanner;

import controller.AuthController;

//Nesta class, vamos ter as mensgaem de login para cada usuario
public class TelaLogin {
	
	private AuthController authController = new AuthController();
	
	public static void login(Scanner sc) {
		System.out.print("Login: ");
		String login = sc.next();
		System.out.print("Senha: ");		
		String senha = sc.next();
		
		AuthController.login();
		
		
	}

	public static void cadastro() {
		System.out.print("Login: ");
		System.out.print("Senha: ");	
		System.out.print("Tipo de usuario: ");
	}
}
