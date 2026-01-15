package principal;

public abstract class Persona { 

    public Persona(String nombre, String apellido, int edad, String equipo) {
		super();
		this.nombre = nombre;
		this.apellido = apellido;
		this.edad = edad;
		this.equipo=equipo;
	}

	protected String nombre; 
	protected String apellido; 
	protected String equipo;
	protected int edad; 

	public String getEquipo() {
		return equipo;
	}
	public void setEquipo(String equipo) {
		this.equipo = equipo;
	}
       public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	public int getEdad() {
		return edad;
	}





	public void setEdad(int edad) {
		this.edad = edad;
	}

	public Persona(String nombre, int edad) { 

        this.nombre = nombre; 

        this.edad = edad; 

    } 

  

     

    public String toString() { 

        return "Nombre: " + nombre + ", Edad: " + edad; 

    } 

} 