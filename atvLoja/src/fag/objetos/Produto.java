package fag.objetos;

public class Produto {
	private String nome;
	private double preco;
	private int estoqueini;
	
	
	public Produto (String nome, double preco, int estoqueini) {
		setNome(nome);
		setPreco(preco);
		setEstoqueIni(estoqueini);
	}

	public void setNome(String nome) {
		if(nome != null && !nome.isBlank()) {
			this.nome = nome;
		}
	}
	
	public String getNome() {
		return nome;
	}
	
	public void setPreco(double preco) {
		if(preco > 0) {
			this.preco = preco;
		}
	}
	
	public double getPreco() {
		return preco;
	}
	
	public void setEstoqueIni(int estoqueini) {
		if(estoqueini >= 0) {
			this.estoqueini = estoqueini;
		}
	}
	
	public int getEstoqueIni() {
		return estoqueini;
	}
	
	
	public String toString() {
        return "Produto: "+nome+" Preco: "+preco+" Estoque: "+estoqueini;
    }
	
}
