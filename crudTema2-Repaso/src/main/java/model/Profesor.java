package model;

public class Profesor {

	// Attributes

	private int idProfesor;
	private String nif_P;
	private String nombre;
	private String especialidad;
	private int tlfn;

	// Constructors
	public Profesor(int idProfesor, String nif_P, String nombre, String especialidad, int tlfn) {
		super();
		this.idProfesor = idProfesor;
		this.nif_P = nif_P;
		this.nombre = nombre;
		this.especialidad = especialidad;
		this.tlfn = tlfn;
	}

	public Profesor(String nif_P, String nombre, String especialidad, int tlfn) {
		super();
		this.nif_P = nif_P;
		this.nombre = nombre;
		this.especialidad = especialidad;
		this.tlfn = tlfn;
	}

	// Getters and Setters

	public int getIdProfesor() {
		return idProfesor;
	}

	public void setIdProfesor(int idProfesor) {
		this.idProfesor = idProfesor;
	}

	public String getNif_P() {
		return nif_P;
	}

	public void setNif_P(String nif_P) {
		this.nif_P = nif_P;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getEspecialidad() {
		return especialidad;
	}

	public void setEspecialidad(String especialidad) {
		this.especialidad = especialidad;
	}

	public int getTlfn() {
		return tlfn;
	}

	public void setTlfn(int tlfn) {
		this.tlfn = tlfn;
	}

	@Override
	public String toString() {
		return "Profesor idProfesor=" + idProfesor + ", nif_P=" + nif_P + ", nombre=" + nombre + ", especialidad="
				+ especialidad + ", tlfn=" + tlfn;
	}

}
