package application;

import view.TelaApp;

public class App {

	public static void main(String[] args) {
		
		// EscolaMaluca - Versão 1.0.0
		
		// Esse pequeno sistema vai servir para colocar em prática todo o conteudo baisco de JAVA e POO. Vamos criar um sistema de CRUD sem SpringBoot e BD
		// Ele vai servir para trabalhar com conceitos de POO, como classes, heranças, interfaces, etc
		// Tratamento de execoes
		// Programacao funcional
		// Listas, set, Map para armazenar as informações
		// Para o usuario acessar e usar o sistema vai ser dados comandos atraves do terminal (console), sendo da propria IDE o cmd.
		
		
		// Vou criar um método chamado Run, que quando iniciar o sistema, vai para a pagina de login pedir as credencias para o usuario
		// Depois, o sistema vai verificar qual o tipo de usuario e monstrar na tela os passos que aquele tipo de usuario pode fazer
		
		TelaApp.run();
	}
}
