
public class Main {
    public static void main(String[] args) {
        Renderer vector = new VectorRenderer();
        Renderer raster = new RasterRenderer();

        Shape circle1 = new Circle(vector, 5);
        Shape circle2 = new Circle(raster, 10);

        Shape square1 = new Square(vector, 4);
        Shape square2 = new Square(raster, 7);

        System.out.println(circle1.draw());
        System.out.println(circle2.draw());
        System.out.println(square1.draw());
        System.out.println(square2.draw());
    }
}
