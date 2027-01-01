package repository;

import java.util.List;

import dados.BDLocal;
import entities.Disciplina;

public class DisciplinaRepository {
	private List<Disciplina> listDisciplinas = BDLocal.getDisciplinas();
	
	public List<Disciplina> getAllDisciplinas() {
		return listDisciplinas;
	}

	public Disciplina getDisciplinaById(Integer id) {
		if(listDisciplinas.isEmpty()) {
			return null;
		}
		return listDisciplinas.get(id);
	}
	
	public Disciplina postDisciplina(Disciplina disciplina) {
		listDisciplinas.add(disciplina);
		Disciplina disciplinaCadastrado = listDisciplinas.get(disciplina.getId());
		return disciplinaCadastrado;
	}
	
	public Disciplina putDisciplina(Integer id, Disciplina disciplina) {
		listDisciplinas.add(disciplina);
		Disciplina disciplinaEditado = listDisciplinas.get(disciplina.getId());
		return disciplinaEditado;
	}
	
	public Boolean deleteDisciplinaById(Integer id) {
		Disciplina disciplinaDelete = listDisciplinas.get(id);
		return listDisciplinas.remove(disciplinaDelete);
	}
}
