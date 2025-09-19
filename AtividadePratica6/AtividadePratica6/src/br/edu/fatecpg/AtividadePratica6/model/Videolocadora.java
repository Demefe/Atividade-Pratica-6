package br.edu.fatecpg.AtividadePratica6.model;

public class Videolocadora {
	private String[] filmes;
	private int[] vezesAlugado;
	private double[] precosLocacao;
	
	private int qtd;
	
	public Videolocadora(int qtd){
		this.qtd = qtd;
		filmes = new String[qtd];
		vezesAlugado = new int[qtd];
		precosLocacao = new double[qtd];
	}
	
	public void setValores(int i, String f, int v, double p) {
		this.filmes[i-1] = f;
		this.vezesAlugado[i-1] = v;
		this.precosLocacao[i-1] = p;
	}
	
	public void listarFilmes() {
		for(int i = 0; i < this.filmes.length; i++) {	
			System.out.print("Filme ---> " + this.filmes[i] + ". Vezes Alugado: " + this.vezesAlugado[i] 
					+ " Preço: " + this.precosLocacao[i] + "\n");
		}
	}
	
	public void calcularFaturamento() {
		double total = 0;
		for(int i = 0; i < this.precosLocacao.length; i++) {
			total += this.precosLocacao[i];
		}
		System.out.println("Total Faturado: " + total);
	}
	
	public void descobrirMaisAlugado() {
		int aux = 0;
		int filme = 0;
		for(int i = 0; i < this.filmes.length; i++) {
			if(this.vezesAlugado[i] > aux) {
				aux = this.vezesAlugado[i];
				filme = i;
			}
		}
		System.out.println("Filme mais alugado: " + this.filmes[filme]);
	}
	
	public void locarFilme(int filmeAlugado) {
		this.vezesAlugado[filmeAlugado] += 1;
		System.out.print("\n");
		listarFilmes();
	}
	
	public void devolverFilme(int filmeDevolvido) {
		System.out.println("Filme: " + this.filmes[filmeDevolvido] + ". Devolvido com sucesso!");
	}

}