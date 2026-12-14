package dao;

import java.util.List;

import model.Alumno;

public interface AlumnoDAO {
	
	// Insertar Alumno
	boolean  insertarAlumno(Alumno alumno);
	// Lista Alumno
	List<Alumno> listarAlumno();
	// Borrar Alumno
	boolean borrarAlumno(int id);
	// Modificar Alumno
	boolean modificarAlumno(Alumno alumno);

}
