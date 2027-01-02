package view;

//Nesta class, vamos ter as mensgaem que o docente pode realizar no sistema
public class TelaDocente {
	public static void acaoDocente() {
		System.out.println("----------   EscolaMaluca   ----------");
		System.out.println("Olá, Bem-vindo, Sr " + TelaApp.getAuthLogado().getLogin());
		System.out.println("O que você deseja fazer?");
		System.out.println("1) Login");
		System.out.println("2) Cadastro de usuario");
		System.out.println("3) Sair");		
		System.out.println("----------   EscolaMaluca   ----------");
	}
}
