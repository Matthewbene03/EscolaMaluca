package entities;

//Nesta class, vamos representar a entidade curso
public class Curso {
	private Integer id;
	private String nome;
	private String nivel;
	
	public Curso(Integer id, String nome, String nivel) {
		this.id = id;
		this.nome = nome;
		this.nivel = nivel;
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

	public String getNivel() {
		return nivel;
	}

	public void setNivel(String nivel) {
		this.nivel = nivel;
	}
}
