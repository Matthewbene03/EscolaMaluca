package entities;

//Nesta class, vamos representar a entidade docente
public class Docente {
	private Integer id;
	private String nome;
	private String email;
	private String matricula;
	private String areaAtuacao;

	public Docente(Integer id, String nome, String email, String matricula, String areaAtuacao) {
		super();
		this.id = id;
		this.nome = nome;
		this.email = email;
		this.matricula = matricula;
		this.areaAtuacao = areaAtuacao;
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

	public String getAreaAtuacao() {
		return areaAtuacao;
	}

	public void setAreaAtuacao(String areaAtuacao) {
		this.areaAtuacao = areaAtuacao;
	}
}
