import java.io.File;

public class Driver {
    public static void main(String[] args) throws Exception {
        Polynomial p = new Polynomial();
        System.out.println("Empty polynomial at x=3: " + p.evaluate(3));
        double[] c1 = {6, -2, 5};
        int[]    e1 = {0,  1,  3};
        Polynomial p1 = new Polynomial(c1, e1);
        double[] c2 = {-9};
        int[]    e2 = {4};
        Polynomial p2 = new Polynomial(c2, e2);
        Polynomial s = p1.add(p2);
        System.out.println("s(0.1) = " + s.evaluate(0.1));
        System.out.println("s has root at 0? " + s.hasRoot(0));
        double[] c3 = {1, 1};
        int[]    e3 = {0, 1};
        Polynomial p3 = new Polynomial(c3, e3);
        double[] c4 = {1, -1};
        int[]    e4 = {0,  1};
        Polynomial p4 = new Polynomial(c4, e4);
        Polynomial product = p3.multiply(p4);
        System.out.println("(1+x)(1-x) at x=3: " + product.evaluate(3));
        System.out.println("(1+x)(1-x) has root at 1? " + product.hasRoot(1));
        s.saveToFile("saved_poly.txt");
        System.out.println("Saved s to saved_poly.txt");
        Polynomial fromFile = new Polynomial(new File("saved_poly.txt"));
        System.out.println("Loaded from file, evaluated at x=0.1: " + fromFile.evaluate(0.1));
        System.out.println("Loaded polynomial matches original? "
                + (Math.abs(fromFile.evaluate(0.1) - s.evaluate(0.1)) < 1e-9));
    }
}