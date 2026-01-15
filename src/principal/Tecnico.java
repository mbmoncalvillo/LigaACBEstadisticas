package principal;

public class Tecnico extends Persona implements Comparable<Tecnico>{
	
	public Tecnico(String nombre, String apellido, int edad, String equipo, String cargo) {
		super(nombre, apellido, edad, equipo);
	
		this.cargo = cargo;
	}
	
	private String cargo;
	
	
	public String getCargo() {
		return cargo;
	}
	public void setCargo(String cargo) {
		this.cargo = cargo;
	}
	@Override
	public int compareTo(Tecnico o) {
		// TODO Auto-generated method stub
		if (this.getEquipo().compareTo(o.getEquipo())==0)
			return this.getCargo().compareTo(o.getCargo());
		return this.getEquipo().compareTo(o.getEquipo());
	}
}
