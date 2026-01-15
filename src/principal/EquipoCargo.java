package principal;

import java.util.HashMap;

public class EquipoCargo {
	private String equipo;
	private HashMap<String,Integer> cargos=new HashMap<>();
	public EquipoCargo(String equipo) {
		super();
		this.equipo = equipo;
		
	}
	@Override
	public String toString() {
		return "EquipoCargo [equipo=" + equipo + ", cargos=" + cargos.toString() + "]";
	}
	public String getEquipo() {
		return equipo;
	}
	public void setEquipo(String equipo) {
		this.equipo = equipo;
	}
	public HashMap<String, Integer> getCargos() {
		return cargos;
	}
	public void setCargos(HashMap<String, Integer> cargos) {
		this.cargos = cargos;
	}
}
