package principiosSolid;

public class Main {

	
		    public static void main(String[] args) {
		        Shape[] shapes = {
		            new Rectangle(5, 10),
		            new Circle(3),
		            new Triangle(6, 4)
		        };

		        AreaCalculator calc = new AreaCalculator();
		        System.out.println("Área total: " + calc.sum(shapes));
		    }
		


	}


