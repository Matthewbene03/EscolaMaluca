package repository;

import java.util.List;

import dados.BDLocal;
import entities.Curso;

public class CursoRepository {
	
	private List<Curso> listCursos = BDLocal.getCursos();
	
	public List<Curso> getAllCursos() {
		return listCursos;
	}

	public Curso getCursoById(Integer id) {
		if(listCursos.isEmpty()) {
			return null;
		}
		return listCursos.get(id);
	}
	
	public Curso postCurso(Curso curso) {
		listCursos.add(curso);
		Curso cursoCadastrado = listCursos.get(curso.getId());
		return cursoCadastrado;
	}
	
	public Curso putCurso(Integer id, Curso curso) {
		listCursos.add(curso);
		Curso cursoEditado = listCursos.get(curso.getId());
		return cursoEditado;
	}
	
	public Boolean deleteCursoById(Integer id) {
		Curso cursoDelete = listCursos.get(id);
		return listCursos.remove(cursoDelete);
	}
}
