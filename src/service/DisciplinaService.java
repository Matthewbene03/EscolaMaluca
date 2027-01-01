package service;

import java.util.List;

import entities.Disciplina;
import repository.DisciplinaRepository;

public class DisciplinaService {
	private DisciplinaRepository disciplinaRepository = new DisciplinaRepository();
	
	public List<Disciplina> getAllDisciplinas() {
		if(disciplinaRepository.getAllDisciplinas().isEmpty()) {
			throw new RuntimeException("Lista de disciplinas vazia!");
		}
		return disciplinaRepository.getAllDisciplinas();
	}

	public Disciplina getDisciplinaById(Integer id) {
		if(disciplinaRepository.getDisciplinaById(id) == null) {
			throw new RuntimeException("Não existe um disciplina com o id: " + id);
		}
		return disciplinaRepository.getDisciplinaById(id);
	}
	
	public Disciplina postDisciplina(Disciplina disciplina) {
		Disciplina disciplinaExiste = disciplinaRepository.getDisciplinaById(disciplina.getId());
		
		if(disciplinaExiste != null) {
			throw new IllegalArgumentException("Esse disciplina já existe, não pode ser cadastrado novamente!");
		}
		
		return disciplinaRepository.postDisciplina(disciplina);
	}
	
	public Disciplina putDisciplina(Integer id, Disciplina disciplina) {
		Disciplina disciplinaExiste = disciplinaRepository.getDisciplinaById(disciplina.getId());
		
		if(disciplinaExiste == null) {
			throw new IllegalArgumentException("Esse disciplina não existe, não pode ser editado!");
		}
		
		return disciplinaRepository.putDisciplina(id, disciplina);
	}
	
	public Boolean deleteDisciplinaById(Integer id) {
		Disciplina disciplinaExiste = disciplinaRepository.getDisciplinaById(id);
		
		if(disciplinaExiste == null) {
			throw new IllegalArgumentException("Esse disciplina não existe, não pode ser deletado!");
		}
		
		return disciplinaRepository.deleteDisciplinaById(id);
	}
}
