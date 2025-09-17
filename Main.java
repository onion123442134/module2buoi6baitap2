//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Test Point2D ===");
        Point2D p1 = new Point2D();
        Point2D p2 = new Point2D(3.5f, 7.2f);

        System.out.println("p1 = " + p1);
        System.out.println("p2 = " + p2);

        p1.setX(1.1f);
        p1.setY(2.2f);
        System.out.println("Sau khi setX, setY: " + p1);

        p1.setXY(5.5f, 6.6f);
        System.out.println("Sau khi setXY: " + p1);

        float[] xy = p2.getXY();
        System.out.println("Tọa độ p2: x=" + xy[0] + ", y=" + xy[1]);

        System.out.println("\n=== Test Point3D ===");
        Point3D p3d1 = new Point3D();
        Point3D p3d2 = new Point3D(1.5f, 2.5f, 3.5f);

        System.out.println("p3d1 = " + p3d1);
        System.out.println("p3d2 = " + p3d2);

        p3d1.setZ(9.9f);
        System.out.println("Sau khi setZ: " + p3d1);

        p3d1.setXYZ(7.7f, 8.8f, 9.9f);
        System.out.println("Sau khi setXYZ: " + p3d1);

        float[] xyz = p3d2.getXYZ();
        System.out.println("Tọa độ p3d2: x=" + xyz[0] + ", y=" + xyz[1] + ", z=" + xyz[2]);
    }
}