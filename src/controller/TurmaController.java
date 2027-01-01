package controller;

import java.util.List;

import entities.Turma;
import service.TurmaService;

public class TurmaController {
	private TurmaService turmaService = new TurmaService();
	
	public List<Turma> getAllTurmas() {
		return turmaService.getAllTurmas();
	}

	public Turma getTurmaById(Integer id) {
		return turmaService.getTurmaById(id);
	}
	
	public Turma postTurma(Turma turma) {
		return turmaService.postTurma(turma);
	}
	
	public Turma putTurma(Integer id, Turma turma) {
		return turmaService.putTurma(id, turma);
	}
	
	public Boolean deleteTurmaById(Integer id) {
		return turmaService.deleteTurmaById(id);
	}
}
