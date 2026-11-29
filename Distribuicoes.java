public class Distribuicoes {
    public static double nivel(double v) {
        if (v >= 1) {
            return v / 100;
        }
        return v;
    }

    public static double normal(double z) {
        if (z == Double.POSITIVE_INFINITY) {
            return 1;
        }
        if (z == Double.NEGATIVE_INFINITY) {
            return 0;
        }
        double t = 1 / (1 + 0.2316419 * Math.abs(z));
        double d = 0.3989423 * Math.exp(-z * z / 2);
        double p = d * t * (0.3193815 + t * (-0.3565638 + t * (1.781478 + t * (-1.821256 + t * 1.330274))));
        if (z >= 0) {
            return 1 - p;
        }
        return p;
    }

    public static double normalInversa(double p) {
        double a = -10;
        double b = 10;
        for (int i = 0; i < 100; i++) {
            double m = (a + b) / 2;
            if (normal(m) < p) {
                a = m;
            } else {
                b = m;
            }
        }
        return (a + b) / 2;
    }

    public static double lnGamma(double x) {
        double r = 0;
        while (x > 1) {
            x = x - 1;
            r = r + Math.log(x);
        }
        if (x == 0.5) {
            r = r + 0.5 * Math.log(Math.PI);
        }
        return r;
    }

    public static double betaIncompleta(double x, double a, double b) {
        if (x <= 0) {
            return 0;
        }
        if (x >= 1) {
            return 1;
        }
        if (x > (a + 1) / (a + b + 2)) {
            return 1 - betaIncompleta(1 - x, b, a);
        }
        double lnB = lnGamma(a) + lnGamma(b) - lnGamma(a + b);
        double prefixo = Math.exp(a * Math.log(x) + b * Math.log(1 - x) - lnB) / a;
        double termo = 1;
        double soma = 1;
        for (int n = 0; n < 100000; n++) {
            termo = termo * x * (a + b + n) / (a + n + 1);
            soma = soma + termo;
            if (termo < 1e-14 * soma) {
                break;
            }
        }
        return prefixo * soma;
    }

    public static double tAcumulada(double t, int gl) {
        double x = gl / (gl + t * t);
        double caudas = betaIncompleta(x, gl / 2.0, 0.5);
        if (t >= 0) {
            return 1 - caudas / 2;
        }
        return caudas / 2;
    }

    public static double tInversa(double p, int gl) {
        if (p == 0.5) {
            return 0;
        }
        if (p < 0.5) {
            return -tInversa(1 - p, gl);
        }
        double a = 0;
        double b = 1;
        while (tAcumulada(b, gl) < p) {
            b = b * 2;
        }
        for (int i = 0; i < 100; i++) {
            double m = (a + b) / 2;
            if (tAcumulada(m, gl) < p) {
                a = m;
            } else {
                b = m;
            }
        }
        return (a + b) / 2;
    }

    public static double quiQuadradoAcumulada(double x, int gl) {
        if (x <= 0) {
            return 0;
        }
        double a = gl / 2.0;
        double xx = x / 2;
        double prefixo = Math.exp(a * Math.log(xx) - xx - lnGamma(a + 1));
        double termo = 1;
        double soma = 1;
        for (int n = 1; n < 100000; n++) {
            termo = termo * xx / (a + n);
            soma = soma + termo;
            if (termo < 1e-14 * soma) {
                break;
            }
        }
        return Math.min(1, prefixo * soma);
    }

    public static double quiQuadradoInversa(double p, int gl) {
        double a = 0;
        double b = gl;
        while (quiQuadradoAcumulada(b, gl) < p) {
            b = b * 2;
        }
        for (int i = 0; i < 100; i++) {
            double m = (a + b) / 2;
            if (quiQuadradoAcumulada(m, gl) < p) {
                a = m;
            } else {
                b = m;
            }
        }
        return (a + b) / 2;
    }

    public static double fAcumulada(double f, int gl1, int gl2) {
        if (f <= 0) {
            return 0;
        }
        double x = gl1 * f / (gl1 * f + gl2);
        return betaIncompleta(x, gl1 / 2.0, gl2 / 2.0);
    }

    public static double fInversa(double p, int gl1, int gl2) {
        double a = 0;
        double b = 1;
        while (fAcumulada(b, gl1, gl2) < p) {
            b = b * 2;
        }
        for (int i = 0; i < 100; i++) {
            double m = (a + b) / 2;
            if (fAcumulada(m, gl1, gl2) < p) {
                a = m;
            } else {
                b = m;
            }
        }
        return (a + b) / 2;
    }

    public static double acumulada(String dist, double x, int gl1, int gl2) {
        if (dist.equals("Z")) {
            return normal(x);
        }
        if (dist.equals("t")) {
            return tAcumulada(x, gl1);
        }
        if (dist.equals("Qui-quadrado")) {
            return quiQuadradoAcumulada(x, gl1);
        }
        return fAcumulada(x, gl1, gl2);
    }

    public static double inversa(String dist, double p, int gl1, int gl2) {
        if (dist.equals("Z")) {
            return normalInversa(p);
        }
        if (dist.equals("t")) {
            return tInversa(p, gl1);
        }
        if (dist.equals("Qui-quadrado")) {
            return quiQuadradoInversa(p, gl1);
        }
        return fInversa(p, gl1, gl2);
    }
}
