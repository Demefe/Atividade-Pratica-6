package br.edu.fatecpg.AtividadePratica6.view;
import br.edu.fatecpg.AtividadePratica6.model.*;

public class Main {

	public static void main(String[] args) {
	
		System.out.println("--- Exercicio 1 ---");
		Videolocadora v1 = new Videolocadora(3);
		v1.setValores(1, "Tá Dando Onda", 4, 2.5);
		v1.setValores(2, "Arraste-me para o Inferno", 1, 5);
		v1.setValores(3, "A Ilha do Medo", 15, 3);
		v1.listarFilmes();
		v1.calcularFaturamento();
		v1.descobrirMaisAlugado();
		v1.locarFilme(1);
		v1.devolverFilme(1);
		
		System.out.println("\n--- Exercicio 2 ---");
		Biblioteca b1 = new Biblioteca(3);
		b1.setValores(1, "Diário de Um Banana", 15, 1.50);
		b1.setValores(2, "Jardim das Borboletas", 2, 1.50);
		b1.setValores(3, "Jogos Vorazes", 7, 1.50);
		b1.listarLivros();
		b1.calcularMultaAcumulada();
		b1.calcularMediaAtraso();
		b1.emprestarLivro(1);
		b1.devolverLivro(1);
	}

}
