import java.io.File;
import java.io.PrintWriter;
import java.util.Scanner;

public class Polynomial {
    double[] coefficients;
    int[] exponents;

    public Polynomial() {
        this.coefficients = new double[0];
        this.exponents = new int[0];
    }

    public Polynomial(double[] coefficients, int[] exponents) {
        this.coefficients = coefficients;
        this.exponents = exponents;
    }

    public Polynomial(File f) throws Exception {
        Scanner sc = new Scanner(f);
        String line = sc.nextLine().trim();
        sc.close();
        int count = 1;
        for (int i = 1; i < line.length(); i++) {
            if (line.charAt(i) == '+' || line.charAt(i) == '-') {
                count++;
            }
        }
        coefficients = new double[count];
        exponents = new int[count];
        int index = 0;
        int i = 0;
        while (i < line.length()) {
            double sign = 1.0;
            if (line.charAt(i) == '-') {
                sign = -1.0;
                i++;
            } else if (line.charAt(i) == '+') {
                i++;
            }
            int coeffStart = i;
            while (i < line.length() && line.charAt(i) != 'x' && line.charAt(i) != '+' && line.charAt(i) != '-') {
                i++;
            }
            double coeff = coeffStart == i ? 1.0 : Double.parseDouble(line.substring(coeffStart, i));
            coefficients[index] = coeff * sign;
            if (i < line.length() && line.charAt(i) == 'x') {
                i++;
                int expStart = i;
                while (i < line.length() && line.charAt(i) != '+' && line.charAt(i) != '-') {
                    i++;
                }
                exponents[index] = expStart == i ? 1 : Integer.parseInt(line.substring(expStart, i));
            } else {
                exponents[index] = 0;
            }
            index++;
        }
    }

    private double coeffFor(int exp) {
        for (int i = 0; i < exponents.length; i++)
            if (exponents[i] == exp) return coefficients[i];
        return 0.0;
    }

    public Polynomial add(Polynomial p) {
        int[] allExp = new int[this.exponents.length + p.exponents.length];
        int len = 0;
        for (int e : this.exponents) allExp[len++] = e;
        outer:
        for (int e : p.exponents) {
            for (int i = 0; i < len; i++) if (allExp[i] == e) continue outer;
            allExp[len++] = e;
        }
        double[] resCoeff = new double[len];
        int[] resExp = new int[len];
        int resultLen = 0;
        for (int i = 0; i < len; i++) {
            double sum = this.coeffFor(allExp[i]) + p.coeffFor(allExp[i]);
            if (sum != 0.0) { resCoeff[resultLen] = sum; resExp[resultLen++] = allExp[i]; }
        }
        double[] fc = new double[resultLen];
        int[] fe = new int[resultLen];
        for (int i = 0; i < resultLen; i++) { fc[i] = resCoeff[i]; fe[i] = resExp[i]; }
        return new Polynomial(fc, fe);
    }

    public Polynomial multiply(Polynomial p) {
        int maxLen = this.coefficients.length * p.coefficients.length;
        double[] resCoeff = new double[maxLen];
        int[] resExp = new int[maxLen];
        int len = 0;
        for (int i = 0; i < this.coefficients.length; i++) {
            for (int j = 0; j < p.coefficients.length; j++) {
                int exp = this.exponents[i] + p.exponents[j];
                double coeff = this.coefficients[i] * p.coefficients[j];
                boolean found = false;
                for (int k = 0; k < len; k++) {
                    if (resExp[k] == exp) {
                        resCoeff[k] += coeff;
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    resCoeff[len] = coeff;
                    resExp[len] = exp;
                    len++;
                }
            }
        }
        int nonZero = 0;
        for (int i = 0; i < len; i++) {
            if (resCoeff[i] != 0.0) nonZero++;
        }
        double[] fc = new double[nonZero];
        int[] fe = new int[nonZero];
        int idx = 0;
        for (int i = 0; i < len; i++) {
            if (resCoeff[i] != 0.0) {
                fc[idx] = resCoeff[i];
                fe[idx++] = resExp[i];
            }
        }
        return new Polynomial(fc, fe);
    }

    public double evaluate(double x) {
        double sum = 0;
        for (int i = 0; i < this.coefficients.length; i++) {
            sum += this.coefficients[i] * Math.pow(x, exponents[i]);
        }
        return sum;
    }

    public boolean hasRoot(double x) {
        return this.evaluate(x) == 0.0;
    }

    public void saveToFile(String f) throws Exception {
        PrintWriter pw = new PrintWriter(f);
        for (int i = 0; i < this.coefficients.length; i++) {
            double c = coefficients[i];
            if (i > 0 && c > 0) {
                pw.print('+');
            }
            if (exponents[i] == 0) {
                pw.print((long) c == c ? (long) c : c);
            } else {
                if (c == -1.0) {
                    pw.print('-');
                } else if (c != 1.0) {
                    pw.print((long) c == c ? (long) c : c);
                }
                pw.print('x');
                if (exponents[i] != 1) {
                    pw.print(exponents[i]);
                }
            }
        }
        pw.close();
    }
}