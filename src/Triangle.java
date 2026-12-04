//Andrea Marquez
//Lab3 - Encapsulation

public class Triangle {
	private double sideA;
	private double sideB;
	private double sideC;
	public static final String POLYGONSHAPE = "Triangle"; 
	public static final double DEFAULT_SIDE = 1; 
	
	public Triangle() {
		sideA = 1;
		sideB = 1;
		sideC = 1;
	}
	public Triangle(double a, double b, double c) {
			
		if (isTriangle(a, b, c)) {
			this.sideA = a;
			this.sideB = b;
			this.sideC = c;
		} else {
			this.sideA = DEFAULT_SIDE;
			this.sideB = DEFAULT_SIDE;
			this.sideC = DEFAULT_SIDE;
		}
	}
	//constructors - don't return anything
	public Triangle(double [] sides) { //array constructor
		
		if (isTriangle(sides)) {
			this.sideA = sides[0];
			this.sideB = sides[1];
			this.sideC = sides[2];
		} else {
			this.sideA = DEFAULT_SIDE;
			this.sideB = DEFAULT_SIDE;
			this.sideC = DEFAULT_SIDE;
		}
	}
	
	public Triangle(Triangle triangle) { 
		
		if (triangle == null) {
			this.sideA = DEFAULT_SIDE;
			this.sideB = DEFAULT_SIDE;
			this.sideC = DEFAULT_SIDE;
		} else {
			this.sideA = triangle.getSideA();
			this.sideB = triangle.getSideB();
			this.sideC = triangle.getSideC();
		}
	}	
	
	 
	// SIDE getters
	public double getSideA() {
		return sideA;
	}
	public double getSideB() {
		return sideB;
	}
	public double getSideC() {
		return sideC;
	}
	//getSides(): Return an array with the lengths of all three sides in order from A to C.

	public double [] getSides() {
		
		return new double[] {getSideA(), getSideB(), getSideC()};
	} 
	//ANGLE GETTERS
	//each on of them should return units in degree
	public double getAngleA() {
		return Triangle.lawOfCosines(sideB, sideC, sideA);
	}
	public double getAngleB() {
		return Triangle.lawOfCosines(sideC, sideA, sideB);
	}
	public double getAngleC() { 
		return Triangle.lawOfCosines(sideA, sideB, sideC);
	}
	
	//double []getAngles(): Return an array with the three interior angles in order from A to C.
	public double [] getAngles() {
		//rtrn new double[] {val1,val2,val3};
		return new double[] {getAngleA(), getAngleB(), getAngleC()};
	}
	//SIDE SETTERS 
	//boolean
	public boolean setSideA(double sideA) {
		if (isTriangle(sideA, this.sideB, this.sideC)) {
			this.sideA = sideA;
			return true;
		} else {
			return false;	
		}
	} 
	public boolean setSideB(double sideB) {
		if (isTriangle(this.sideA, sideB, this.sideC)) {
			this.sideB = sideB;
			return true;
		} else {
			return false;	
		}
	}
	public boolean setSideC(double sideC) {
		if (isTriangle(this.sideA, this.sideB, sideC)) {
			this.sideC = sideC;
			return true;
		} else {
			return false;	
		}
	}
	
	public boolean setSides(double side[]) {
		if (side == null || side.length != 3) {
			return false;
		}	
		if( isTriangle(side[0], side[1], side[2])) {
			this.sideA = side[0];
			this.sideB = side[1];
			this.sideC = side[2];
		} else {
			return false;
		}
		return true; 
	} 
	 
	public static boolean isTriangle(double a, double b, double c) {
		return (a + b > c) && (a + c > b) && (b + c > a);
	} 
	
	public static boolean isTriangle(double [] sides) {
		if (sides == null || sides.length != 3) {
			return false;
		}
		return isTriangle(sides[0], sides[1], sides[2]);
	}  
	
	//done
	public static double lawOfCosines(double a, double b, double c) {
		double cosC = (a * a + b * b - c * c)/(2 * a * b);
		double radians = Math.acos(cosC);
		double degrees = Math.toDegrees(radians);
		return degrees;  
	} 
	
	public String toString(){
		
		return String.format("Triangle(%.4f, %.4f, %.4f)", sideA, sideB, sideC);
	}
	
  
}
