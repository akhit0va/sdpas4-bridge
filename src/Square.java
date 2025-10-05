
// Square.java
// Specific shape: square.
// Principle: No code duplication (DRY) — common logic is located in Shape.
public class Square extends Shape {
    private double side;

    public Square(Renderer renderer, double side) {
        super(renderer);
        this.side = side;
    }

    @Override
    public String draw() {
        return renderer.renderShape("Square with side " + side);
    }
}
