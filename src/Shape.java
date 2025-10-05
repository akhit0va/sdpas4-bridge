// Shape.java
// Abstract class: "bridge" between the shape and the rendering method.
// Principle: Abstraction separates high-level logic (Shape) from low-level implementation (Renderer).
public abstract class Shape {
    protected Renderer renderer; // Dependency Injection через конструктор

    public Shape(Renderer renderer) {
        this.renderer = renderer;
    }

    // Абстрактный метод, который реализуют конкретные фигуры.
    public abstract String draw();
}
