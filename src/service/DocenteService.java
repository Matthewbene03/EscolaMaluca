package service;

import java.util.List;

import entities.Docente;
import repository.DocenteRepository;

public class DocenteService {
	private DocenteRepository docenteRepository = new DocenteRepository();
	
	public List<Docente> getAllDocentes() {
		if(docenteRepository.getAllDocentes().isEmpty()) {
			throw new RuntimeException("Lista de docentes vazia!");
		}
		return docenteRepository.getAllDocentes();
	}

	public Docente getDocenteById(Integer id) {
		if(docenteRepository.getDocenteById(id) == null) {
			throw new RuntimeException("Não existe um docente com o id: " + id);
		}
		return docenteRepository.getDocenteById(id);
	}
	
	public Docente postDocente(Docente docente) {
		Docente docenteExiste = docenteRepository.getDocenteById(docente.getId());
		
		if(docenteExiste != null) {
			throw new IllegalArgumentException("Esse docente já existe, não pode ser cadastrado novamente!");
		}
		
		return docenteRepository.postDocente(docente);
	}
	
	public Docente putDocente(Integer id, Docente docente) {
		Docente docenteExiste = docenteRepository.getDocenteById(docente.getId());
		
		if(docenteExiste == null) {
			throw new IllegalArgumentException("Esse docente não existe, não pode ser editado!");
		}
		
		return docenteRepository.putDocente(id, docente);
	}
	
	public Boolean deleteDocenteById(Integer id) {
		Docente docenteExiste = docenteRepository.getDocenteById(id);
		
		if(docenteExiste == null) {
			throw new IllegalArgumentException("Esse docente não existe, não pode ser deletado!");
		}
		
		return docenteRepository.deleteDocenteById(id);
	}
}
