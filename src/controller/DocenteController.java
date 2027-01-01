package controller;

import java.util.List;

import entities.Docente;
import service.DocenteService;

public class DocenteController {
	private DocenteService docenteService = new DocenteService();
	
	public List<Docente> getAllDocentes() {
		return docenteService.getAllDocentes();
	}

	public Docente getDocenteById(Integer id) {
		return docenteService.getDocenteById(id);
	}
	
	public Docente postDocente(Docente docente) {
		return docenteService.postDocente(docente);
	}
	
	public Docente putDocente(Integer id, Docente docente) {
		return docenteService.putDocente(id, docente);
	}
	
	public Boolean deleteDocenteById(Integer id) {
		return docenteService.deleteDocenteById(id);
	}
}
