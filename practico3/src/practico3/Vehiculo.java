package practico3;

public abstract class Vehiculo {

	int nroMotor;
	String color;
	String marca;

	public int getNroMotor() {
		return nroMotor;
	}

	public void setNroMotor(int nroMotor) {
		this.nroMotor = nroMotor;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public Vehiculo(int nroMotor, String color, String marca) {
		super();
		this.nroMotor = nroMotor;
		this.color = color;
		this.marca = marca;
	}

	
	
}
