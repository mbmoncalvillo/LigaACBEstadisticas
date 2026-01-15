package principal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.ListIterator;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Persona> acb=new ArrayList<>();
		
		acb.add(new Tecnico("nombre1", "apellido1", 45, "Osasuna", "entrenador"));
		acb.add(new Jugador("nombre14", "apellido14", 45, "delantero", "Osasuna"));
		acb.add(new Tecnico("nombre12", "apellido12", 45, "Osasuna", "masajista"));
		acb.add(new Tecnico("nombre11", "apellido11", 40, "Osasuna", "entrenador"));
		acb.add(new Jugador("nombre15", "apellido15", 45, "portero", "Osasuna"));
		acb.add(new Tecnico("nombre13", "apellido13", 45, "Las Palmas", "entrenador"));
		
		/**** Primera forma ****/
		 System.out.println("**** Primera forma ****");
		// Creamos un arraylist de objetos de una clase auxiliar que contiene:
		 // equipo
		 // cargo
		 // numero de empleados
		LineaListado linea;
		boolean encontrado;
		ArrayList<LineaListado> listado = new ArrayList<>();

		if (!acb.isEmpty()) {
			// Seleccionamos los técnicos y los acumulamos en las lineas del listado
			for (Persona persona : acb) {
				if (persona instanceof Tecnico) {
					encontrado = false;
					for (int i = 0; i < listado.size() && !encontrado; i++) {
						if (listado.get(i).getEquipo().equalsIgnoreCase(((Tecnico) persona).getEquipo())
								&& listado.get(i).getCargo().equalsIgnoreCase(((Tecnico) persona).getCargo())) {
							listado.get(i).setContador(listado.get(i).getContador() + 1);
							encontrado = true;
						}
					}
					// Si no lo hemos encontrado, entonces añadimos al array un nuevo elemento
					if (!encontrado) {
						linea = new LineaListado(((Tecnico) persona).getEquipo(), ((Tecnico) persona).getCargo(), 1);
						listado.add(linea);
					}
				}
			}
			// Puede que no se hayan introducido técnicos
			if (!listado.isEmpty()) {
				// Ordenamos el array por orden alfabético de equipos, de esta manera ordenamos
				// por equipos
				Collections.sort(listado);
				// Imprimimos el listado, agrupando por equipos
				System.out.println("****Estadística de los diferentes cargos agrupada por equipo******");
				String auxEquipo="";
				for (LineaListado lin : listado) {
					if (!(lin.getEquipo().equalsIgnoreCase(auxEquipo))) {
						auxEquipo = lin.getEquipo();
						System.out.println("\nPara el equipo " + auxEquipo + " tenemos: ");
					}
					System.out.println(lin.getCargo() + "\t" + lin.getContador());
				}
			} else {
				System.out.println("No se ha encontrado ningún técnico");
			}
		} else {
			System.out.println("No has introducido personal");
		}
		 /**** Segunda forma ****/
		System.out.println("**** Segunda forma ****");
		// Creamos un arraylist con objetos de la clase EquiposCargo que contiene
		// equipo
		// HashMap de cargo y numero de empleados
		ArrayList<EquipoCargo> aEquipoCargos=new ArrayList<>();
		if (!acb.isEmpty()) 
		{
			for (Persona persona : acb)
			{
				if (persona instanceof Tecnico )  
				{
					if (aEquipoCargos.isEmpty())
					{
						aEquipoCargos.add(new EquipoCargo(persona.getEquipo()));
						aEquipoCargos.get(0).getCargos().put(((Tecnico)persona).getCargo(),1);
						
					}
					else
					{
						encontrado=false;
						ListIterator<EquipoCargo> iterator = aEquipoCargos.listIterator();
						for (EquipoCargo equipoCargo: aEquipoCargos)
						{
							if (equipoCargo.getEquipo().equalsIgnoreCase(((Tecnico)persona).getEquipo()))
							{
								equipoCargo.getCargos().put(((Tecnico)persona).getCargo(), equipoCargo.getCargos().getOrDefault(((Tecnico)persona).getCargo(), 0)+1);
								encontrado=true;
								break;
							}
							
						}
						if (!encontrado)
						{
							aEquipoCargos.add(new EquipoCargo(persona.getEquipo()));
							aEquipoCargos.get(aEquipoCargos.size()-1).getCargos().put(((Tecnico)persona).getCargo(),1);
						}
					}
				}		
			}
		}
		for (EquipoCargo equipoCargo: aEquipoCargos)
			System.out.println(equipoCargo.toString());
	}
	
}
