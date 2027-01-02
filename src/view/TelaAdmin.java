package view;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.util.Scanner;

import controller.AlunoController;
import entities.Aluno;

//Nesta class, vamos ter as mensgaem que o admin pode realizar no sistema
public class TelaAdmin {
	private static AlunoController alunoController = new AlunoController();

	public static void acaoAdmin(Scanner sc) {
		Integer respostaUsuario = -1;
		do {
			System.out.println("----------   EscolaMaluca   ----------");
			System.out.println("Olá, Bem-vindo, Sr " + TelaApp.getAuthLogado().getLogin());
			System.out.println("O que você deseja fazer?");
			System.out.println("1) Gerenciar alunos");
			System.out.println("2) Gerenciar docentes");
			System.out.println("3) Gerenciar cursos");
			System.out.println("4) Gerenciar disciplinas");
			System.out.println("5) Gerenciar turmas");
			System.out.println("6) Gerenciar usuários");
			System.out.println("0) Sair");
			System.out.println("----------------------------------");
			System.out.print("Sua acao: ");
			respostaUsuario = sc.nextInt();

			switch (respostaUsuario) {
			case 1: {
				subMenuAcaoAluno(sc);
				break;
			}
			case 2: {
				subMenuAcaoDocente();
				break;
			}
			case 3: {
				subMenuAcaoCurso();
				break;
			}
			case 4: {
				subMenuAcaoDisciplina();
				break;
			}
			case 5: {
				subMenuAcaoTurma();
				break;
			}
			case 6: {
				subMenuAcaoUsuario();
				break;
			}
			case 0: {
				break;
			}
			default:
				throw new IllegalArgumentException("Unexpected value: " + respostaUsuario);
			}

		} while (respostaUsuario != 0);
	}

	public static void subMenuAcaoAluno(Scanner sc) {
		Integer respostaUsuario = -1;
		do {
		System.out.println("1) Buscar todos os alunos");
		System.out.println("2) Buscar aluno por ID");
		System.out.println("3) Cadastrar aluno");
		System.out.println("4) Editar aluno");
		System.out.println("5) Deletar aluno");
		System.out.println("0) Voltar");
		System.out.print("Sua acao: ");
		respostaUsuario = sc.nextInt();
		
		switch (respostaUsuario) {
		case 1: {
			alunoController.getAllAlunos().forEach(a -> System.out.println(a));
			break;
		}
		case 2: {
			System.out.print("Informe o ID: ");
			Integer id = sc.nextInt();
			System.out.println(alunoController.getAlunoById(id));
			break;
		}
		case 3: {
			System.out.println("Informe os dados do aluno: ");
			System.out.print("ID: ");
			Integer id = sc.nextInt();
			System.out.print("Nome: ");
			String nome = sc.next();
			System.out.print("Email: ");
			String email = sc.next();
			System.out.print("matricula: ");
			String matricula = sc.next();
			System.out.print("Sexo (M/F): ");
			Character sexo = sc.next().charAt(0);
			System.out.print("Data de nascimento (dd/mm/yyyy): ");
			LocalDate dataNascimento = LocalDate.parse(sc.next(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
			System.out.print("Celular: ");
			String celular = sc.next();

			Aluno alunoNovo = new Aluno(id, nome, email, matricula, sexo, dataNascimento, celular);
			alunoController.postAluno(alunoNovo);
			break;
		}
		case 4: {
			System.out.println("Informe os dados do aluno para atualizar: ");
			System.out.print("ID: ");
			Integer id = sc.nextInt();
			System.out.print("Nome: ");
			String nome = sc.next();
			System.out.print("Email: ");
			String email = sc.next();
			System.out.print("matricula: ");
			String matricula = sc.next();
			System.out.print("Sexo (M/F): ");
			Character sexo = sc.next().charAt(0);
			System.out.print("Data de nascimento (dd/mm/yyyy): ");
			LocalDate dataNascimento = LocalDate.parse(sc.next(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
			System.out.print("Celular: ");
			String celular = sc.next();

			Aluno alunoNovo = new Aluno(id, nome, email, matricula, sexo, dataNascimento, celular);			
			alunoController.putAluno(id, alunoNovo);
			break;
		}
		case 5: {
			System.out.print("Informe o ID: ");
			Integer id = sc.nextInt();
			alunoController.deleteAlunoById(id);
			break;
		}
		case 0: {
			break;
		}
		default:
			throw new IllegalArgumentException("Unexpected value: " + respostaUsuario);
		}
		
		} while (respostaUsuario != 0);
	}

	public static void subMenuAcaoDocente() {
		System.out.println("1) Buscar todos os docente");
		System.out.println("2) Buscar docente por ID");
		System.out.println("3) Cadastrar docente");
		System.out.println("4) Editar docente");
		System.out.println("5) Deletar docente");
		System.out.println("0) Voltar");
	}

	public static void subMenuAcaoCurso() {
		System.out.println("1) Buscar todos os cursos");
		System.out.println("2) Buscar curso por ID");
		System.out.println("3) Cadastrar cursos");
		System.out.println("4) Editar cursos");
		System.out.println("5) Deletar cursos");
		System.out.println("0) Voltar");
	}

	public static void subMenuAcaoDisciplina() {
		System.out.println("1) Buscar todos os disciplina");
		System.out.println("2) Buscar disciplina por ID");
		System.out.println("3) Cadastrar disciplina");
		System.out.println("4) Editar disciplina");
		System.out.println("5) Deletar disciplina");
		System.out.println("0) Voltar");
	}

	public static void subMenuAcaoTurma() {
		System.out.println("1) Buscar todos os turma");
		System.out.println("2) Buscar turma por ID");
		System.out.println("3) Cadastrar turma");
		System.out.println("4) Editar turma");
		System.out.println("5) Deletar turma");
		System.out.println("0) Voltar");
	}

	public static void subMenuAcaoUsuario() {
		System.out.println("1) Buscar todos os usuario");
		System.out.println("2) Buscar usuario por ID");
		System.out.println("3) Cadastrar usuario");
		System.out.println("4) Editar usuario");
		System.out.println("5) Deletar usuario");
		System.out.println("0) Voltar");
	}
}
