public class Polynomial {
    double[] coefficients;

    public Polynomial() {
        this.coefficients = new double[0];
    }

    public Polynomial(double[] coefficients) {
        this.coefficients = coefficients;
    }

    public Polynomial add(Polynomial p) {
        int max_length = Math.max(this.coefficients.length, p.coefficients.length);
        double[] result = new double[max_length];
        for (int i = 0; i < max_length; i++) {
            double term1 = 0.0;
            double term2 = 0.0;
            if (i < this.coefficients.length) {
                term1 = this.coefficients[i];
            } else {
                term1 = 0.0;
            }
            if (i < p.coefficients.length) {
                term2 = p.coefficients[i];
            } else {
                term2 = 0.0;
            }

            result[i] = term1 + term2;
        }
        return new Polynomial(result);
    }

    public double evaluate(double x) {
        double sum = 0;
        for (int i = 0; i < this.coefficients.length; i++) {
            sum += this.coefficients[i] * Math.pow(x, i);
        }
        return sum;
    }

    public boolean hasRoot(double x) {
        return this.evaluate(x) == 0.0;
    }
}