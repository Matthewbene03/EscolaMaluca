package service;

import java.util.List;

import entities.Curso;
import repository.CursoRepository;

public class CursoService {
	private CursoRepository cursoRepository = new CursoRepository();
	
	public List<Curso> getAllCursos() {
		if(cursoRepository.getAllCursos().isEmpty()) {
			throw new RuntimeException("Lista de cursos vazia!");
		}
		return cursoRepository.getAllCursos();
	}

	public Curso getCursoById(Integer id) {
		if(cursoRepository.getCursoById(id) == null) {
			throw new RuntimeException("Não existe um curso com o id: " + id);
		}
		return cursoRepository.getCursoById(id);
	}
	
	public Curso postCurso(Curso curso) {
		Curso cursoExiste = cursoRepository.getCursoById(curso.getId());
		
		if(cursoExiste != null) {
			throw new IllegalArgumentException("Esse curso já existe, não pode ser cadastrado novamente!");
		}
		
		return cursoRepository.postCurso(curso);
	}
	
	public Curso putCurso(Integer id, Curso curso) {
		Curso cursoExiste = cursoRepository.getCursoById(curso.getId());
		
		if(cursoExiste == null) {
			throw new IllegalArgumentException("Esse curso não existe, não pode ser editado!");
		}
		
		return cursoRepository.putCurso(id, curso);
	}
	
	public Boolean deleteCursoById(Integer id) {
		Curso cursoExiste = cursoRepository.getCursoById(id);
		
		if(cursoExiste == null) {
			throw new IllegalArgumentException("Esse curso não existe, não pode ser deletado!");
		}
		
		return cursoRepository.deleteCursoById(id);
	}
}
