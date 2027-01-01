package entities;

import java.time.LocalDate;

//Nesta class, vamos representar a entidade aluno
public class Aluno {
	private Integer id;
	private String nome;
	private String email;
	private String matricula;
	private Character sexo;
	private LocalDate dataNascimento;
	private String celular;
	
	public Aluno(Integer id, String nome, String email, String matricula, Character sexo, LocalDate dataNascimento,
			String celular) {
		this.id = id;
		this.nome = nome;
		this.email = email;
		this.matricula = matricula;
		this.sexo = sexo;
		this.dataNascimento = dataNascimento;
		this.celular = celular;
	}

	public Aluno(Integer id, String nome, String email, Character sexo) {
		this.id = id;
		this.nome = nome;
		this.email = email;
		this.sexo = sexo;
	}

	public Integer getId() {
		return id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getMatricula() {
		return matricula;
	}

	public Character getSexo() {
		return sexo;
	}

	public void setSexo(Character sexo) {
		this.sexo = sexo;
	}

	public LocalDate getDataNascimento() {
		return dataNascimento;
	}

	public void setDataNascimento(LocalDate dataNascimento) {
		this.dataNascimento = dataNascimento;
	}

	public String getCelular() {
		return celular;
	}

	public void setCelular(String celular) {
		this.celular = celular;
	}
}
