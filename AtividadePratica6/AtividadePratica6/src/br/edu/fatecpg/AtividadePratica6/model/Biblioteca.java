package br.edu.fatecpg.AtividadePratica6.model;

public class Biblioteca {
	private String[] livros;
	private int[] diasAtraso;
	private double[] multaPorDia;
	private String[] livrosDisponiveis;
	
private int qtd;
	
	public Biblioteca(int qtd){
		this.qtd = qtd;
		livros = new String[qtd];
		diasAtraso = new int[qtd];
		multaPorDia = new double[qtd];
		livrosDisponiveis = new String[qtd];
	}
	
	public void setValores(int i, String l, int d, double m) {
		this.livros[i-1] = l;
		this.diasAtraso[i-1] = d;
		this.multaPorDia[i-1] = m;
	}
	
	public void listarLivros() {
		for(int i = 0; i < this.livros.length; i++) {	
			System.out.print("Livro ---> " + this.livros[i] + ". Dias de Atraso: " + this.diasAtraso[i] 
					+ " Multa por dia: " + this.multaPorDia[i] + "\n");
		}
	}
	public void calcularMultaAcumulada() {
		double totalDias = 0;
		for(int i = 0; i < this.diasAtraso.length; i++) {
			totalDias += this.diasAtraso[i];
		}
		double total = this.multaPorDia[0] * totalDias;
		System.out.println("Total de Multas Acumuladas: " + total);
	}
	public void calcularMediaAtraso() {
		double totalDias = 0;
		for(int i = 0; i < this.diasAtraso.length; i++) {
			totalDias += this.diasAtraso[i];
		}
		double media = totalDias / this.livros.length;
		System.out.println("Média Dias de Atraso: " + media);
	}
	public void emprestarLivro(int livro) {
		int indice = livro;
		for(int i = 0; i < this.livros.length; i++) {
			this.livrosDisponiveis[i] = this.livros[i];
			System.out.println(this.livrosDisponiveis[i]);
		}
		System.out.println("\n");
		String livroEmprestado = this.livrosDisponiveis[indice];
		for(int i = 0; i < this.livros.length; i++) {
			if(this.livrosDisponiveis[i] == livroEmprestado) {
				this.livrosDisponiveis[i] = "Livro Indisponível no Momento";
			}
		}
		for(int i = 0; i < this.livrosDisponiveis.length; i++) {
			System.out.println(this.livrosDisponiveis[i]);	
		}	
		System.out.println("O livro emprestado foi: " + livroEmprestado);
	}
	public void devolverLivro(int livroD) {
			int indice = livroD;
			String livroDevolvido = this.livros[indice];
			int diasAtraso = this.diasAtraso[indice];
			double totalMulta = diasAtraso * this.multaPorDia[indice];
			System.out.println("Livro Devolvido: " + livroDevolvido);
			System.out.println("Valor Total de Multa: " + totalMulta);
		}
}