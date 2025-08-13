package POO;

public class Objeto_carro {

	public static void main(String[] args) {

		Carro carro1 = new Carro();
		Carro carro2 = new Carro();

		carro1.setModelo("Corolla XEI");
		carro1.setMarca("Toyota");
		carro1.setCor("Branco");
		carro1.setPlaca("IZA9N67");
		carro1.setAno(2019);

		carro2.setModelo("Etios XLS");
		carro2.setMarca("Toyota");
		carro2.setCor("Cinza");
		carro2.setPlaca("FLV7T14");
		carro2.setAno(2015);

		System.out.println("----- CARRO 1 -----");
		System.out.println(carro1.getModelo());
		System.out.println(carro1.getMarca());
		System.out.println(carro1.getCor());
		System.out.println(carro1.getPlaca());
		System.out.println(carro1.getAno());

		System.out.println("----- CARRO 2 -----");
		System.out.println(carro2.getModelo());
		System.out.println(carro2.getMarca());
		System.out.println(carro2.getCor());
		System.out.println(carro2.getPlaca());
		System.out.println(carro2.getAno());

	}

}
