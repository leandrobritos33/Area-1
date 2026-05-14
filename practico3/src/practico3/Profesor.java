package practico3;

public class Profesor extends Persona {

	String especialidad;
	int cantidadHrs;
	double sueldo;

	public String getEspecialidad() {
		return especialidad;
	}

	public void setEspecialidad(String especialidad) {
		this.especialidad = especialidad;
	}

	public int getCantidadHrs() {
		return cantidadHrs;
	}

	public void setCantidadHrs(int cantidadHrs) {
		this.cantidadHrs = cantidadHrs;
	}

	public double getSueldo() {
		return sueldo;
	}

	public void setSueldo(double sueldo) {
		this.sueldo = sueldo;
	}

	public Profesor(String nombre, String apelido, int cedula, String especialidad, int cantidadHrs, double sueldo) {
		super(nombre, apelido, cedula);
		this.especialidad = especialidad;
		this.cantidadHrs = cantidadHrs;
		this.sueldo = sueldo;
	}

}
