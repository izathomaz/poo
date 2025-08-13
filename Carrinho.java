package POO;

public class Carrinho {

	String marca;
	String altura;
	String largura;
	String cor;

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getAltura() {
		return altura;
	}

	public void setAltura(String altura) {
		this.altura = altura;
	}

	public String getLargura() {
		return largura;
	}

	public void setLargura(String largura) {
		this.largura = largura;
	}

	public String getCor() {
		return cor;
	}

	public void setCor(String cor) {
		this.cor = cor;
	}

	public String Capacidade() {
		return "Seu limite de ocupação é de 35 notebooks!";
	}

	public String Mobilidade() {
		return "Suas rodas facilitam a locomoção!";
	}

	public String Carregar() {
		return "Possibilita recarregar os notebooks!";
	}

	public String Fechar() {
		return "Lembre-se de trancar ao fechar o carrinho!";
	}

}
