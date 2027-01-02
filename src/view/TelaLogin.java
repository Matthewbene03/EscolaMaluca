package view;

import java.util.Scanner;

import controller.AuthController;
import entities.AuthUsuarios;
import entities.enums.TipoUsuario;

//Nesta class, vamos ter as mensgaem de login para cada usuario
public class TelaLogin {
	
	private static AuthController authController = new AuthController();
	
	public static AuthUsuarios login(Scanner sc) {
		System.out.print("Login: ");
		String login = sc.next();
		System.out.print("Senha: ");		
		String senha = sc.next();

		AuthUsuarios authExiste = authController.getAuthUsuariosByLogin(new AuthUsuarios(login, senha));
		if(authExiste == null) {
			throw new RuntimeException("Login: " + login + " não existe, faça o seu cadastro!");
		}
		
		return authExiste;
	}

	public static AuthUsuarios cadastro(Scanner sc) {
		System.out.print("Login: ");
		String login = sc.next();
		System.out.print("Senha: ");	
		String senha = sc.next();
		System.out.print("Tipo de usuario: ");
		String tipoUsuario = sc.next();
		
		AuthUsuarios authExiste = authController.postAuthUsuarios(new AuthUsuarios(login, senha, TipoUsuario.valueOf(tipoUsuario)));
		return authExiste;
	}
}
