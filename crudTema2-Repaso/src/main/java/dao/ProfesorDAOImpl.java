package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import conexion.Conexion;
import model.Profesor;

public class ProfesorDAOImpl implements ProfesorDAO {

	/**
	 * Este método me sirve para insertar un profesor
	 */
	@Override
	public boolean insertarProfesor(Profesor profesor) {
		String sql = "INSERT INTO Profesor(nif_P,nombre,especialidad,tlfn) VALUES(?,?,?,?)";

		Connection conexion = Conexion.conectarBD();
		try {
			PreparedStatement ps = conexion.prepareStatement(sql);

			ps.setString(1, profesor.getNif_P());
			ps.setString(2, profesor.getNombre());
			ps.setString(3, profesor.getEspecialidad());
			ps.setInt(4, profesor.getTlfn());

			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			System.out.println("Error dentro de SQL");
			return false;
		}
	}

	/**
	 * Este método me sirve para listar a todos los Profesores
	 */

	@Override
	public List<Profesor> listarProfesor() {
		List<Profesor> listaProfesores = new ArrayList<>();
		String sql = "SELECT * FROM Profesor";
		Connection conexion = Conexion.conectarBD();
		try {
			PreparedStatement ps = conexion.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				Profesor profe = new Profesor(rs.getInt("idProfesor"), rs.getString("nif_P"), rs.getString("nombre"),
						rs.getString("especialidad"), rs.getInt("tlfn"));
				listaProfesores.add(profe);
			}
			return listaProfesores;
		} catch (SQLException e) {
			System.out.println("Error dentro de SQL");
			return listaProfesores;
		}

	}

	/**
	 * Con este método borro a un profesor
	 */
	@Override
	public boolean borrarProfesor(int id) {
		String sql = "DELETE FROM Profesor WHERE idProfesor = ?";
		Connection conexion = Conexion.conectarBD();
		try {
			PreparedStatement ps = conexion.prepareStatement(sql);
			ps.setInt(1, id);
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			System.out.println("Error dentro de SQL");
			return false;
		}
	}

	/**
	 * Con este método modifico a un profesor
	 */
	@Override
	public boolean modificarProfesor(Profesor profesor) {
		String sql = "UPDATE Profesor SET nif_P = ? , nombre = ?, especialidad = ?, tlfn = ? WHERE Idprofesor = ?";
		Connection conexion = Conexion.conectarBD();
		try {
			PreparedStatement ps = conexion.prepareStatement(sql);
			ps.setString(1, profesor.getNif_P());
			ps.setString(2, profesor.getNombre());
			ps.setString(3, profesor.getEspecialidad());
			ps.setInt(4, profesor.getTlfn());
			ps.setInt(5, profesor.getIdProfesor());
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			System.out.println("Error en SQL");
			return false;
		}
	}

}
