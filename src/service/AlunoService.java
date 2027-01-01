package service;

import java.util.List;

import entities.Aluno;
import repository.AlunoRepository;

public class AlunoService {
	private AlunoRepository alunoRepository = new AlunoRepository();
	
	public List<Aluno> getAllAlunos() {
		if(alunoRepository.getAllAlunos().isEmpty()) {
			throw new RuntimeException("Lista de alunos vazia!");
		}
		return alunoRepository.getAllAlunos();
	}

	public Aluno getAlunoById(Integer id) {
		if(alunoRepository.getAlunoById(id) == null) {
			throw new RuntimeException("Não existe um aluno com o id: " + id);
		}
		return alunoRepository.getAlunoById(id);
	}
	
	public Aluno postAluno(Aluno aluno) {
		Aluno alunoExiste = alunoRepository.getAlunoById(aluno.getId());
		
		if(alunoExiste != null) {
			throw new IllegalArgumentException("Esse aluno já existe, não pode ser cadastrado novamente!");
		}
		
		return alunoRepository.postAluno(aluno);
	}
	
	public Aluno putAluno(Integer id, Aluno aluno) {
		Aluno alunoExiste = alunoRepository.getAlunoById(aluno.getId());
		
		if(alunoExiste == null) {
			throw new IllegalArgumentException("Esse aluno não existe, não pode ser editado!");
		}
		
		return alunoRepository.putAluno(id, aluno);
	}
	
	public Boolean deleteAlunoById(Integer id) {
		Aluno alunoExiste = alunoRepository.getAlunoById(id);
		
		if(alunoExiste == null) {
			throw new IllegalArgumentException("Esse aluno não existe, não pode ser deletado!");
		}
		
		return alunoRepository.deleteAlunoById(id);
	}
}
