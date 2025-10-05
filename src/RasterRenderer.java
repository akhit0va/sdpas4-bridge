// RasterRenderer.java
// A concrete implementation of Renderer for raster graphics.
// Principle: easily extendable without changing existing code (Open/Closed Principle).
public class RasterRenderer implements Renderer {
    @Override
    public String renderShape(String shape) {
        return "Drawing " + shape + " as RASTER graphics";
    }
}
