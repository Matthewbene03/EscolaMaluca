package controller;

import java.util.List;

import entities.Curso;
import service.CursoService;

public class CursoController {
	private CursoService cursoService = new CursoService();
	
	public List<Curso> getAllCursos() {
		return cursoService.getAllCursos();
	}

	public Curso getCursoById(Integer id) {
		return cursoService.getCursoById(id);
	}
	
	public Curso postCurso(Curso aluno) {
		return cursoService.postCurso(aluno);
	}
	
	public Curso putCurso(Integer id, Curso aluno) {
		return cursoService.putCurso(id, aluno);
	}
	
	public Boolean deleteCursoById(Integer id) {
		return cursoService.deleteCursoById(id);
	}
}
