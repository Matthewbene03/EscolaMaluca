package dados;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import entities.Aluno;
import entities.AuthUsuarios;
import entities.Curso;
import entities.Disciplina;
import entities.Docente;
import entities.Turma;

// Nesta class, vamos utilizar para guardas as informações dos dados que o sistema vai precisar acessar. Visto que, não vamos utilizar um banco de dados para isso no momento
// Os dados utilizados pelo sistema são:
// 1) Lista de usuarios que acessa o sistema
// 2) Lista de dados de cada entidade
public class BDLocal {
	
	private static Set<AuthUsuarios> authUsuarios = new HashSet<>();
	private static List<Aluno> alunos = new ArrayList();
	private static List<Curso> cursos = new ArrayList();
	private static List<Turma> turmas = new ArrayList();
	private static List<Disciplina> disciplinas = new ArrayList();
	private static List<Docente> docentes = new ArrayList();
	
	public static Set<AuthUsuarios> getAuthUsuarios() {
		return authUsuarios;
	}
	public static List<Aluno> getAlunos() {
		return alunos;
	}
	public static List<Curso> getCursos() {
		return cursos;
	}
	public static List<Turma> getTurmas() {
		return turmas;
	}
	public static List<Disciplina> getDisciplinas() {
		return disciplinas;
	}
	public static List<Docente> getDocentes() {
		return docentes;
	}
}
