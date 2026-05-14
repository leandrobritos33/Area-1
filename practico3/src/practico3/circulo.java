package practico3;

public class circulo extends FormaGeometrica {

	double radio;
	double diametro;
	double puntoMedio;

	public double getRadio() {
		return radio;
	}

	public void setRadio(double radio) {
		this.radio = radio;
	}

	public double getDiametro() {
		return diametro;
	}

	public void setDiametro(double diametro) {
		this.diametro = diametro;
	}

	public double getPuntoMedio() {
		return puntoMedio;
	}

	public void setPuntoMedio(double puntoMedio) {
		this.puntoMedio = puntoMedio;
	}

	public circulo(double perimetro, double area, String color, double radio, double diametro, double puntoMedio) {
		super(perimetro, area, color);
		this.radio = radio;
		this.diametro = diametro;
		this.puntoMedio = puntoMedio;
	}

}
