package principal;
public class LineaListado implements Comparable<LineaListado>{
	
	//Atributos
	private String equipo;
	private String cargo;
	private int contador;
	
	//Constructor
	public LineaListado(String equipo, String cargo, int contador) {
		super();
		this.equipo = equipo;
		this.cargo = cargo;
		this.contador = contador;
	}

	public String getEquipo() {
		return equipo;
	}

	public void setEquipo(String equipo) {
		this.equipo = equipo;
	}

	public String getCargo() {
		return cargo;
	}

	public void setCargo(String cargo) {
		this.cargo = cargo;
	}

	public int getContador() {
		return contador;
	}

	public void setContador(int contador) {
		this.contador = contador;
	}

	@Override
	public int compareTo(LineaListado o) {
		
		return this.equipo.compareToIgnoreCase(o.getEquipo());
	}
}	
