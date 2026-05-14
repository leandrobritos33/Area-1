package practico3;

public class Director extends Persona {

	double sueldo;
	String email;
	String horario;

	public double getSueldo() {
		return sueldo;
	}

	public void setSueldo(double sueldo) {
		this.sueldo = sueldo;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getHorario() {
		return horario;
	}

	public void setHorario(String horario) {
		this.horario = horario;
	}

	public Director(String nombre, String apelido, int cedula, double sueldo, String email, String horario) {
		super(nombre, apelido, cedula);
		this.sueldo = sueldo;
		this.email = email;
		this.horario = horario;
	}

}
