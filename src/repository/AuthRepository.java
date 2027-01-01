package repository;

import java.util.Set;
import dados.BDLocal;
import entities.AuthUsuarios;

public class AuthRepository {
	
	private Set<AuthUsuarios> listAuthUsuarioss = BDLocal.getAuthUsuarios();
	
	public Set<AuthUsuarios> getAllAuthUsuarioss() {
		return listAuthUsuarioss;
	}

	public AuthUsuarios getAuthUsuariosByLogin(AuthUsuarios auth) {
		if(listAuthUsuarioss.isEmpty()) {
			return null;
		}
		AuthUsuarios authEncontrado = listAuthUsuarioss.stream()
										.filter(u -> u.getLogin().equals(auth.getLogin()) && u.getSenha().equals(auth.getSenha()))
										.findFirst()
										.orElse(null);
		return authEncontrado;
	}
	
	public AuthUsuarios postAuthUsuarios(AuthUsuarios authUsuarios) {
		listAuthUsuarioss.add(authUsuarios);
		return authUsuarios;
	}
	
	public AuthUsuarios putAuthUsuarios(AuthUsuarios authUsuarios) {
		listAuthUsuarioss.add(authUsuarios);
		return authUsuarios;
	}
	
	public Boolean deleteAuthUsuariosByLogin(AuthUsuarios auth) {
		AuthUsuarios authUsuariosDelete = getAuthUsuariosByLogin(auth);
		return listAuthUsuarioss.remove(authUsuariosDelete);
	}

}
