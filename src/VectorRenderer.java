
// VectorRenderer.java
// A concrete Renderer implementation for vector graphics.
// Principle: Single Responsibility — responsible only for vector rendering.
public class VectorRenderer implements Renderer {
    @Override
    public String renderShape(String shape) {
        return "Drawing " + shape + " as VECTOR graphics";
    }
}
