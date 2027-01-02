package entities;

import entities.enums.TipoUsuario;

public class AuthUsuarios {
	private String login;
	private String senha;
	private TipoUsuario tipoUsuario;
	
	public AuthUsuarios(String login, String senha) {
		this.login = login;
		this.senha = senha;
	}
	
	public AuthUsuarios(String login, String senha, TipoUsuario tipoUsuario) {
		this.login = login;
		this.senha = senha;
		this.tipoUsuario = tipoUsuario;
	}

	public String getLogin() {
		return login;
	}

	public void setLogin(String login) {
		this.login = login;
	}

	public String getSenha() {
		return senha;
	}

	public void setSenha(String senha) {
		this.senha = senha;
	}

	public TipoUsuario getTipoUsuario() {
		return tipoUsuario;
	}

	public void setTipoUsuario(TipoUsuario tipoUsuario) {
		this.tipoUsuario = tipoUsuario;
	}
}
