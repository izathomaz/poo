package POO;

public class Objeto_carrinho {

	public static void main(String[] args) {

		Carrinho carrinho1 = new Carrinho();

		// atributos
		carrinho1.setMarca("É um produto da marca TES Guardian");
		carrinho1.setAltura("Possui 1 metro de altura");
		carrinho1.setLargura("Possui 80 centímetros de largura");
		carrinho1.setCor("Vem na cor Cinza");

		System.out.println("----- CARRINHO 1 -----");
		System.out.println(carrinho1.getMarca());
		System.out.println(carrinho1.getAltura());
		System.out.println(carrinho1.getLargura());
		System.out.println(carrinho1.getCor());
		System.out.println(carrinho1.Capacidade());
		System.out.println(carrinho1.Mobilidade());
		System.out.println(carrinho1.Carregar());
		System.out.println(carrinho1.Fechar());

		// metodos

	}

}
