package controller;

import java.util.List;

import entities.Aluno;
import service.AlunoService;

public class AlunoController {
	private AlunoService alunoService = new AlunoService();
	
	public List<Aluno> getAllAlunos() {
		return alunoService.getAllAlunos();
	}

	public Aluno getAlunoById(Integer id) {
		return alunoService.getAlunoById(id);
	}
	
	public Aluno postAluno(Aluno aluno) {
		return alunoService.postAluno(aluno);
	}
	
	public Aluno putAluno(Integer id, Aluno aluno) {
		return alunoService.putAluno(id, aluno);
	}
	
	public Boolean deleteAlunoById(Integer id) {
		return alunoService.deleteAlunoById(id);
	}
}
