import java.util.Arrays;

/** A 2-D or 3-D vector. All operations return new objects and never change this one. */
public class Vector {

    private final double[] c;

    /** Makes a 2-D vector (x, y). */
    public Vector(double x, double y) {
        c = new double[] {x, y};
    }

    /** Makes a 3-D vector (x, y, z). */
    public Vector(double x, double y, double z) {
        c = new double[] {x, y, z};
    }

    /** Number of coordinates: 2 or 3. */
    public int dim() {
        return c.length;
    }

    /** Coordinate at index 0, 1 or 2. */
    public double get(int i) {
        return c[i];
    }

    public Vector add(Vector o) {
        return combine(o, 1);
    }

    public Vector subtract(Vector o) {
        return combine(o, -1);
    }

    /** Returns a new vector where each coordinate is multiplied by s. */
    public Vector scale(double s) {
        double[] r = new double[dim()];
        for (int i = 0; i < dim(); i++) {
            r[i] = c[i] * s;
        }
        return new Vector(r);
    }

    /** Returns this dot o: sum of matching coordinate products. */
    public double dotProduct(Vector o) {
        checkSameDim(o);
        double sum = 0;
        for (int i = 0; i < dim(); i++) {
            sum += c[i] * o.c[i];
        }
        return sum;
    }

    private Vector combine(Vector o, int sign) {
        checkSameDim(o);
        double[] r = new double[dim()];
        for (int i = 0; i < dim(); i++) {
            r[i] = c[i] + sign * o.c[i];
        }
        return new Vector(r);
    }

    private void checkSameDim(Vector o) {
        if (dim() != o.dim()) {
            throw new IllegalArgumentException(
                    "Need two vectors of the same dimension: " + dim() + " and " + o.dim());
        }
    }

    /** Builds a vector from an array of 2 or 3 values. */
    private Vector(double[] values) {
        c = values;
    }

    @Override
    public String toString() {
        return Arrays.toString(c);
    }

    public static void main(String[] args) {
        Vector a = new Vector(1, 2, 3);
        Vector b = new Vector(4, 5, 6);
        Vector p = new Vector(1, 2);
        Vector q = new Vector(3, 4);

        System.out.println("2-D: p = " + p + ", q = " + q);
        System.out.println("p.add(q)      = " + p.add(q));
        System.out.println("p.subtract(q) = " + p.subtract(q));
        System.out.println("p.scale(2)    = " + p.scale(2));
        System.out.println("p.dotProduct(q) = " + p.dotProduct(q));
        System.out.println("After the calls: p = " + p + ", q = " + q);

        System.out.println();
        System.out.println("3-D: a = " + a + ", b = " + b);
        System.out.println("a.add(b)      = " + a.add(b));
        System.out.println("a.subtract(b) = " + a.subtract(b));
        System.out.println("b.scale(0.5)  = " + b.scale(0.5));
        System.out.println("a.dotProduct(b) = " + a.dotProduct(b));
        System.out.println("After the calls: a = " + a + ", b = " + b);

        // Check that the originals did not change.
        boolean unchanged = p.get(0) == 1 && p.get(1) == 2
                && q.get(0) == 3 && q.get(1) == 4
                && a.get(0) == 1 && a.get(1) == 2 && a.get(2) == 3
                && b.get(0) == 4 && b.get(1) == 5 && b.get(2) == 6;
        System.out.println();
        System.out.println("Originals unchanged: " + unchanged);
    }
}
