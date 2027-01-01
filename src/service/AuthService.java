package service;

import java.util.Set;

import entities.AuthUsuarios;
import repository.AuthRepository;

public class AuthService {
	
	private AuthRepository authRepository = new AuthRepository();
	
	public Set<AuthUsuarios> getAllAuthUsuarioss() {
		if(authRepository.getAllAuthUsuarioss().isEmpty()) {
			throw new RuntimeException("Lista de authUsuarioss vazia!");
		}
		return authRepository.getAllAuthUsuarioss();
	}

	public AuthUsuarios getAuthUsuariosByLogin(AuthUsuarios auth) {
		if(authRepository.getAuthUsuariosByLogin(auth) == null) {
			throw new RuntimeException("Não existe um authUsuarios com o login: " + auth.getLogin());
		}
		return authRepository.getAuthUsuariosByLogin(auth);
	}
	
	public AuthUsuarios postAuthUsuarios(AuthUsuarios authUsuarios) {
		AuthUsuarios authUsuariosExiste = authRepository.getAuthUsuariosByLogin(authUsuarios);
		
		if(authUsuariosExiste != null) {
			throw new IllegalArgumentException("Esse authUsuarios já existe, não pode ser cadastrado novamente!");
		}
		
		return authRepository.postAuthUsuarios(authUsuarios);
	}
	
	public AuthUsuarios putAuthUsuarios(AuthUsuarios authUsuarios) {
		AuthUsuarios authUsuariosExiste = authRepository.getAuthUsuariosByLogin(authUsuarios);
		
		if(authUsuariosExiste == null) {
			throw new IllegalArgumentException("Esse authUsuarios não existe, não pode ser editado!");
		}
		
		return authRepository.putAuthUsuarios(authUsuarios);
	}
	
	public Boolean deleteAuthUsuariosByLogin(AuthUsuarios auth) {
		AuthUsuarios authUsuariosExiste = authRepository.getAuthUsuariosByLogin(auth);
		
		if(authUsuariosExiste == null) {
			throw new IllegalArgumentException("Esse authUsuarios não existe, não pode ser deletado!");
		}
		
		return authRepository.deleteAuthUsuariosByLogin(auth);
	}

}
