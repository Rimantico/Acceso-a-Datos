package main;

import java.util.List;

import conexion.Conexion;
import dao.AlumnoDAOimpl;
import model.Alumno;
import model.Alumno.Estado;

public class MainAlumno {

	public static void main(String[] args) {
		// Crear Alumno
		
		AlumnoDAOimpl dao = new AlumnoDAOimpl();
		
		// Conexion
		
		Conexion.conectarBD();

//		// Insertar un Alumno
		
		Alumno alumno1 = new Alumno("Jorge", "2007-4-7", 1234567, Estado.APROBADO);

		if (dao.insertarAlumno(alumno1)) {
			System.out.println("Alumno insertado correctamente");
		} else {
			System.out.println("Error al insertar el alumno");
		}
//		
		// Lista de todos los Alumnos
//		
		List<Alumno> lista = dao.listarAlumno();
		for(Alumno alumno : lista) {
			System.out.println(alumno);
		}
		
		// Borrar a un Alumno
		
		if(dao.borrarAlumno(1)) {
			System.out.println("Usuario borrado de forma correcta");
		}else
			System.out.println("Error al borrar al usuario");
		
		// Actualizar a un Alumno
		
		Alumno editar = new Alumno(3, "Marla", "2007-10-14", 633721365, Estado.REVISION);
		
		if(dao.modificarAlumno(editar)) {
			System.out.println("Alumno editado de forma correcta");
		}else
			System.out.println("El alumno no ha sido borrado de forma correcta");
	}

}
