
public class ShapeArray {
	public static void main(String[] args) {
		Shape sphere = new Sphere(15);
		Shape cylinder = new Cylinder(5, 10);
		Shape cone = new Cone(5, 10);
		
		Shape[] shapeArray = {sphere, cylinder, cone};
		
		for (Shape shape : shapeArray) {
			System.out.println(shape);
		}
	}
}
