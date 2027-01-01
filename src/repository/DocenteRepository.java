package repository;

import java.util.List;

import dados.BDLocal;
import entities.Docente;

public class DocenteRepository {
	private List<Docente> listDocentes = BDLocal.getDocentes();
	
	public List<Docente> getAllDocentes() {
		return listDocentes;
	}

	public Docente getDocenteById(Integer id) {
		if(listDocentes.isEmpty()) {
			return null;
		}
		return listDocentes.get(id);
	}
	
	public Docente postDocente(Docente docente) {
		listDocentes.add(docente);
		Docente docenteCadastrado = listDocentes.get(docente.getId());
		return docenteCadastrado;
	}
	
	public Docente putDocente(Integer id, Docente docente) {
		listDocentes.add(docente);
		Docente docenteEditado = listDocentes.get(docente.getId());
		return docenteEditado;
	}
	
	public Boolean deleteDocenteById(Integer id) {
		Docente docenteDelete = listDocentes.get(id);
		return listDocentes.remove(docenteDelete);
	}
}
