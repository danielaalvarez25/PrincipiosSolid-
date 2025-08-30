package principiosSolid;

public class Triangle implements Shape {
	
	private final double base;
	private final double height;
	
	public Triangle(double base, double height) {
		super();
		this.base = base;
		this.height = height;
	}
	public double getArea() {
		return getHeight() *getBase()/2;
	}
	

	public double getBase() {
		return base;
	}

	public double getHeight() {
		return height;
	}
	
	
	}


