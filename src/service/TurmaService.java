package service;

import java.util.List;

import entities.Turma;
import repository.TurmaRepository;

public class TurmaService {
	private TurmaRepository turmaRepository = new TurmaRepository();
	
	public List<Turma> getAllTurmas() {
		if(turmaRepository.getAllTurmas().isEmpty()) {
			throw new RuntimeException("Lista de turmas vazia!");
		}
		return turmaRepository.getAllTurmas();
	}

	public Turma getTurmaById(Integer id) {
		if(turmaRepository.getTurmaById(id) == null) {
			throw new RuntimeException("Não existe um turma com o id: " + id);
		}
		return turmaRepository.getTurmaById(id);
	}
	
	public Turma postTurma(Turma turma) {
		Turma turmaExiste = turmaRepository.getTurmaById(turma.getId());
		
		if(turmaExiste != null) {
			throw new IllegalArgumentException("Esse turma já existe, não pode ser cadastrado novamente!");
		}
		
		return turmaRepository.postTurma(turma);
	}
	
	public Turma putTurma(Integer id, Turma turma) {
		Turma turmaExiste = turmaRepository.getTurmaById(turma.getId());
		
		if(turmaExiste == null) {
			throw new IllegalArgumentException("Esse turma não existe, não pode ser editado!");
		}
		
		return turmaRepository.putTurma(id, turma);
	}
	
	public Boolean deleteTurmaById(Integer id) {
		Turma turmaExiste = turmaRepository.getTurmaById(id);
		
		if(turmaExiste == null) {
			throw new IllegalArgumentException("Esse turma não existe, não pode ser deletado!");
		}
		
		return turmaRepository.deleteTurmaById(id);
	}
}
