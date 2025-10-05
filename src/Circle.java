
// Circle.java
// Specific shape: circle.
// Principle: Clear variable names (radius), clear constructor.
public class Circle extends Shape {
    private double radius;

    public Circle(Renderer renderer, double radius) {
        super(renderer);
        this.radius = radius;
    }

    @Override
    public String draw() {
        return renderer.renderShape("Circle with radius " + radius);
    }
}
