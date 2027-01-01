package entities;

//Nesta class, vamos representar a entidade turma
public class Turma {
	private Integer id;
	private String periodo;
	private String horario;

	public Turma(Integer id, String periodo, String horario) {
		super();
		this.id = id;
		this.periodo = periodo;
		this.horario = horario;
	}

	public Integer getId() {
		return id;
	}

	public String getPeriodo() {
		return periodo;
	}

	public void setPeriodo(String periodo) {
		this.periodo = periodo;
	}

	public String getHorario() {
		return horario;
	}

	public void setHorario(String horario) {
		this.horario = horario;
	}
}
