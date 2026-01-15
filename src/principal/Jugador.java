package principal;

public class Jugador extends Persona {
	private String posicion;
	
	

	public Jugador(String nombre, String apellido, int edad, String posicion, String equipo) {
		super(nombre, apellido, edad,equipo);
		this.posicion=posicion;
		// TODO Auto-generated constructor stub
	}

	public String getPosicion() {
		return posicion;
	}

	public void setPosicion(String posicion) {
		this.posicion = posicion;
	}
}
