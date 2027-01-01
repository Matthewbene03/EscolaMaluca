package repository;

import java.util.List;

import dados.BDLocal;
import entities.Aluno;

public class AlunoRepository {
	
	private List<Aluno> listAlunos = BDLocal.getAlunos();
	
	public List<Aluno> getAllAlunos() {
		return listAlunos;
	}

	public Aluno getAlunoById(Integer id) {
		if(listAlunos.isEmpty()) {
			return null;
		}
		return listAlunos.get(id);
	}
	
	public Aluno postAluno(Aluno aluno) {
		listAlunos.add(aluno);
		Aluno alunoCadastrado = listAlunos.get(aluno.getId());
		return alunoCadastrado;
	}
	
	public Aluno putAluno(Integer id, Aluno aluno) {
		listAlunos.add(aluno);
		Aluno alunoEditado = listAlunos.get(aluno.getId());
		return alunoEditado;
	}
	
	public Boolean deleteAlunoById(Integer id) {
		Aluno alunoDelete = listAlunos.get(id);
		return listAlunos.remove(alunoDelete);
	}
}
