package gestorDeNotas;

public class Nota {

	private String texto;
	private String autor;
	
	public Nota (String texto) {
		this.texto = texto;
	}
	
	public void mostrar() {
		System.out.println("Nota: " + texto + autor);
	}
}
