package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import conexion.Conexion;
import model.Alumno;
import model.Alumno.Estado;

public class AlumnoDAOimpl implements AlumnoDAO {

	/**
	 * Le paso un objeto de Alumno y mediante ese objeto se crea un nuevo registro
	 * en la base de datos
	 */

	public boolean insertarAlumno(Alumno alumno) {
		String sql = "INSERT INTO Alumno(nombre,fechaNacimiento,tlfn,estado) VALUES (?,?,?,?)";
		try (Connection conexion = Conexion.conectarBD(); PreparedStatement ps = conexion.prepareStatement(sql)) {
			ps.setString(1, alumno.getNombre());
			ps.setString(2, alumno.getFechaNacimiento());
			ps.setInt(3, alumno.getTlfn());
			ps.setString(4, alumno.getEstado().name());
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			System.out.println("Error en SQL");
			return false;
		}

	}

	/**
	 * Me retorna una lista con todos los Alumnos
	 */

	@Override
	public List<Alumno> listarAlumno() {
		List<Alumno> listaAlumno = new ArrayList<>();
		String sql = "SELECT * FROM Alumno";
		try (Connection conexion = Conexion.conectarBD(); PreparedStatement ps = conexion.prepareStatement(sql)) {
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				int numMatricula = rs.getInt("numMatricula");
				String nombre = rs.getString("nombre");
				String fechaNacimiento = rs.getString("fechaNacimiento");
				int tlfn = rs.getInt("tlfn");
				Estado estado = Estado.valueOf(rs.getString("estado"));
				Alumno alumno = new Alumno(numMatricula, nombre, fechaNacimiento, tlfn, estado);
				listaAlumno.add(alumno);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return listaAlumno;
	}

	public boolean borrarAlumno(int id) {
		String sql = "DELETE FROM Alumno WHERE NumMatricula = ?";
		Connection conexion = Conexion.conectarBD(); try {
			PreparedStatement ps = conexion.prepareStatement(sql);
			ps.setInt(1, id);
			return  ps.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean modificarAlumno(Alumno alumno) {
		String sql = "UPDATE Alumno SET nombre = ? , fechaNacimiento = ?, tlfn = ? , estado = ? WHERE NumMatricula = ?" ;
		Connection conexion = Conexion.conectarBD();
		try {
			PreparedStatement ps = conexion.prepareStatement(sql);
			ps.setString(1, alumno.getNombre());
			ps.setString(2, alumno.getFechaNacimiento());
			ps.setInt(3, alumno.getTlfn());
			ps.setString(4, alumno.getEstado().name());
			ps.setInt(5, alumno.getNumMatricula());
			
			return ps.executeUpdate()> 0;
			
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
		
	}

}
