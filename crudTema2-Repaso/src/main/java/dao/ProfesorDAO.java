package dao;

import java.util.List;

import model.Profesor;

public interface ProfesorDAO {

	// Insertar Profesor
	boolean insertarProfesor(Profesor profesor);

	// Lista Profesor
	List<Profesor> listarProfesor();

	// Borrar Profesor
	boolean borrarProfesor(int id);

	// Modificar Profesor
	boolean modificarProfesor(Profesor profesor);

}
