package entities;

//Nesta class, vamos representar a entidade disciplina
public class Disciplina {
	private Integer id;
	private String nome;
	private String codigo;
	private String cargaHoraria;
	private String natureza;

	public Disciplina(Integer id, String nome, String codigo, String cargaHoraria, String natureza) {
		this.id = id;
		this.nome = nome;
		this.codigo = codigo;
		this.cargaHoraria = cargaHoraria;
		this.natureza = natureza;
	}

	public String getCodigo() {
		return codigo;
	}

	public String getCargaHoraria() {
		return cargaHoraria;
	}

	public void setCargaHoraria(String cargaHoraria) {
		this.cargaHoraria = cargaHoraria;
	}

	public String getNatureza() {
		return natureza;
	}

	public void setNatureza(String natureza) {
		this.natureza = natureza;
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

}
