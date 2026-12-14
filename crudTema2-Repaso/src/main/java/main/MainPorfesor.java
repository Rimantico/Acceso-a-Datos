package main;

import java.util.List;

import dao.ProfesorDAOImpl;
import model.Profesor;

public class MainPorfesor {

	public static void main(String[] args) {
		// Con esto accederemos a el crud
		
		ProfesorDAOImpl dao = new ProfesorDAOImpl();
		
		// Introducir un profesor. Simplemente creamos un objeto de Profesor y despues lo pasamos por el crud
		
		Profesor nachete = new Profesor("26791055B", "Nachete", "Informática", 323322234);
		
		if(dao.insertarProfesor(nachete)){
			System.out.println("Profesor introducido correctamente");
		}else
			System.out.println("El profesor no ha sido introducido correctamente");
		
		// Listar los profesores
		
		List<Profesor> listaProfesores = dao.listarProfesor();
		
		for(Profesor profe : listaProfesores) {
			System.out.println(profe);
		}
		
		// Borrar Profesores
		
		if(dao.borrarProfesor(1)) {
			System.out.println("Profesor borrado Correctamente");
		}else
			System.out.println("Error en la eliminación de un profesor");
		
		// Actualizar Profesor
		
		Profesor carlitos = new Profesor(1,"12345678A", "Nachete", "Informática", 323322234);

		if(dao.modificarProfesor(carlitos)) {
			System.out.println("Profesor actulizado correctamente");
		}else
			System.out.println("Error en la actualización del profesor");

	}

}
