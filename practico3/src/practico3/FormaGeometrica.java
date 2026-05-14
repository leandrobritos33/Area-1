package practico3;

public abstract class FormaGeometrica {

	double perimetro;
	double area;
	String color;

	public double getPerimetro() {
		return perimetro;
	}

	public void setPerimetro(double perimetro) {
		this.perimetro = perimetro;
	}

	public double getArea() {
		return area;
	}

	public void setArea(double area) {
		this.area = area;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public FormaGeometrica(double perimetro, double area, String color) {
		super();
		this.perimetro = perimetro;
		this.area = area;
		this.color = color;
	}

}
