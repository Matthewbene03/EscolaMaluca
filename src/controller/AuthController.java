package controller;

import java.util.Set;

import entities.AuthUsuarios;
import service.AuthService;

public class AuthController {
	
	private AuthService authService = new AuthService();
	
	public Set<AuthUsuarios> getAllAuthUsuarioss() {
		return authService.getAllAuthUsuarioss();
	}

	public AuthUsuarios getAuthUsuariosByLogin(AuthUsuarios auth) {
		return authService.getAuthUsuariosByLogin(auth);
	}
	
	public AuthUsuarios postAuthUsuarios(AuthUsuarios aluno) {
		return authService.postAuthUsuarios(aluno);
	}
	
	public AuthUsuarios putAuthUsuarios(AuthUsuarios aluno) {
		return authService.putAuthUsuarios(aluno);
	}
	
	public Boolean deleteAuthUsuariosByLogin(AuthUsuarios auth) {
		return authService.deleteAuthUsuariosByLogin(auth);
	}
}
