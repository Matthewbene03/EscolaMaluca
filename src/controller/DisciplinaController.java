package controller;

import java.util.List;

import entities.Disciplina;
import service.DisciplinaService;

public class DisciplinaController {
	private DisciplinaService disciplinaService = new DisciplinaService();
	
	public List<Disciplina> getAllDisciplinas() {
		return disciplinaService.getAllDisciplinas();
	}

	public Disciplina getDisciplinaById(Integer id) {
		return disciplinaService.getDisciplinaById(id);
	}
	
	public Disciplina postDisciplina(Disciplina aluno) {
		return disciplinaService.postDisciplina(aluno);
	}
	
	public Disciplina putDisciplina(Integer id, Disciplina aluno) {
		return disciplinaService.putDisciplina(id, aluno);
	}
	
	public Boolean deleteDisciplinaById(Integer id) {
		return disciplinaService.deleteDisciplinaById(id);
	}
}
