package repository;

import java.util.List;

import dados.BDLocal;
import entities.Turma;

public class TurmaRepository {
	private List<Turma> listTurmas = BDLocal.getTurmas();
	
	public List<Turma> getAllTurmas() {
		return listTurmas;
	}

	public Turma getTurmaById(Integer id) {
		if(listTurmas.isEmpty()) {
			return null;
		}
		return listTurmas.get(id);
	}
	
	public Turma postTurma(Turma turma) {
		listTurmas.add(turma);
		Turma turmaCadastrado = listTurmas.get(turma.getId());
		return turmaCadastrado;
	}
	
	public Turma putTurma(Integer id, Turma turma) {
		listTurmas.add(turma);
		Turma turmaEditado = listTurmas.get(turma.getId());
		return turmaEditado;
	}
	
	public Boolean deleteTurmaById(Integer id) {
		Turma turmaDelete = listTurmas.get(id);
		return listTurmas.remove(turmaDelete);
	}
}
