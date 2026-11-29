public class TestesHipoteses {
    public static double[] testeMedia(double media, double mu0, double desvio, boolean varianciaConhecida, int n, double significancia, int tipo) {
        double estat = (media - mu0) / (desvio / Math.sqrt(n));
        System.out.println("Teste para uma média");
        if (varianciaConhecida || n >= 30) {
            return concluir("mu", "" + mu0, tipo, "Z", 0, 0, estat, significancia);
        }
        return concluir("mu", "" + mu0, tipo, "t", n - 1, 0, estat, significancia);
    }

    public static double[] testeDuasMediasConhecidas(double m1, double m2, double sigma1, double sigma2, int n1, int n2, double significancia, int tipo) {
        double estat = (m1 - m2) / Math.sqrt((sigma1 * sigma1) / n1 + (sigma2 * sigma2) / n2);
        System.out.println("Comparação entre duas médias (variâncias conhecidas)");
        return concluir("mu1", "mu2", tipo, "Z", 0, 0, estat, significancia);
    }

    public static double[] testeDuasMediasDesconhecidas(double m1, double m2, double s1, double s2, int n1, int n2, double significancia, int tipo) {
        significancia = Distribuicoes.nivel(significancia);
        System.out.println("Comparação entre duas médias (variâncias desconhecidas)");
        double v1 = (s1 * s1) / n1;
        double v2 = (s2 * s2) / n2;
        if (n1 >= 30 && n2 >= 30) {
            double estat = (m1 - m2) / Math.sqrt(v1 + v2);
            System.out.println("n1 >= 30 e n2 >= 30");
            return concluir("mu1", "mu2", tipo, "Z", 0, 0, estat, significancia);
        }
        if (homogeneas(s1 * s1, s2 * s2, n1, n2, significancia)) {
            double sp2 = ((n1 - 1) * s1 * s1 + (n2 - 1) * s2 * s2) / (n1 + n2 - 2);
            double estat = (m1 - m2) / Math.sqrt(sp2 * (1.0 / n1 + 1.0 / n2));
            System.out.println("Teste F indicou variâncias iguais: usando variância combinada");
            return concluir("mu1", "mu2", tipo, "t", n1 + n2 - 2, 0, estat, significancia);
        }
        double estat = (m1 - m2) / Math.sqrt(v1 + v2);
        double gl = Math.pow(v1 + v2, 2) / ((v1 * v1) / (n1 - 1) + (v2 * v2) / (n2 - 1));
        int g = (int) Math.floor(gl);
        System.out.println("Teste F indicou variâncias diferentes: usando gl de Welch");
        return concluir("mu1", "mu2", tipo, "t", g, 0, estat, significancia);
    }

    public static double[] testeProporcao(double p, double p0, int n, double significancia, int tipo) {
        double estat = (p - p0) / Math.sqrt(p0 * (1 - p0) / n);
        System.out.println("Teste para uma proporção");
        return concluir("p", "" + p0, tipo, "Z", 0, 0, estat, significancia);
    }

    public static double[] testeDuasProporcoes(double p1, int n1, double p2, int n2, double significancia, int tipo) {
        double pc = (p1 * n1 + p2 * n2) / (n1 + n2);
        double estat = (p1 - p2) / Math.sqrt(pc * (1 - pc) * (1.0 / n1 + 1.0 / n2));
        System.out.println("Comparação entre duas proporções");
        return concluir("p1", "p2", tipo, "Z", 0, 0, estat, significancia);
    }

    public static double[] testeVariancia(double s2, double sigma2, int n, double significancia, int tipo) {
        double estat = (n - 1) * s2 / sigma2;
        System.out.println("Teste para uma variância");
        return concluir("sigma^2", "" + sigma2, tipo, "Qui-quadrado", n - 1, 0, estat, significancia);
    }

    public static double[] testeHomogeneidadeVariancias(double s2_1, double s2_2, int n1, int n2, double significancia, int tipo) {
        double estat = s2_1 / s2_2;
        System.out.println("Teste de homogeneidade entre duas variâncias");
        return concluir("sigma1^2", "sigma2^2", tipo, "F", n1 - 1, n2 - 1, estat, significancia);
    }

    public static boolean homogeneas(double s2_1, double s2_2, int n1, int n2, double alfa) {
        double estat = s2_1 / s2_2;
        double inf = Distribuicoes.fInversa(alfa / 2, n1 - 1, n2 - 1);
        double sup = Distribuicoes.fInversa(1 - alfa / 2, n1 - 1, n2 - 1);
        return estat >= inf && estat <= sup;
    }

    public static double[] concluir(String simbolo, String valor, int tipo, String dist, int gl1, int gl2, double estat, double alfa) {
        alfa = Distribuicoes.nivel(alfa);
        double acum = Distribuicoes.acumulada(dist, estat, gl1, gl2);
        double critInf = Double.NaN;
        double critSup = Double.NaN;
        double p;
        boolean rejeita;
        String h1;
        if (tipo == 1) {
            h1 = "H1: " + simbolo + " != " + valor;
            critInf = Distribuicoes.inversa(dist, alfa / 2, gl1, gl2);
            critSup = Distribuicoes.inversa(dist, 1 - alfa / 2, gl1, gl2);
            p = 2 * Math.min(acum, 1 - acum);
            rejeita = estat < critInf || estat > critSup;
        } else if (tipo == 2) {
            h1 = "H1: " + simbolo + " < " + valor;
            critInf = Distribuicoes.inversa(dist, alfa, gl1, gl2);
            p = acum;
            rejeita = estat < critInf;
        } else {
            h1 = "H1: " + simbolo + " > " + valor;
            critSup = Distribuicoes.inversa(dist, 1 - alfa, gl1, gl2);
            p = 1 - acum;
            rejeita = estat > critSup;
        }
        System.out.println("H0: " + simbolo + " = " + valor);
        System.out.println(h1);
        if (dist.equals("Z")) {
            System.out.println("Distribuição utilizada: Z");
        } else if (dist.equals("F")) {
            System.out.println("Distribuição utilizada: F (gl1 = " + gl1 + ", gl2 = " + gl2 + ")");
        } else {
            System.out.println("Distribuição utilizada: " + dist + " (gl = " + gl1 + ")");
        }
        System.out.println("Nível de significância: " + alfa);
        System.out.println("Estatística de teste: " + f(estat));
        if (tipo == 1) {
            System.out.println("Valores críticos: " + f(critInf) + " e " + f(critSup));
        } else if (tipo == 2) {
            System.out.println("Valor crítico: " + f(critInf));
        } else {
            System.out.println("Valor crítico: " + f(critSup));
        }
        System.out.println("p-valor: " + f(p));
        if (rejeita) {
            System.out.println("Conclusão: rejeita H0 (há evidência a favor de H1)");
        } else {
            System.out.println("Conclusão: não rejeita H0 (não há evidência suficiente a favor de H1)");
        }
        System.out.println();
        double r = 0;
        if (rejeita) {
            r = 1;
        }
        return new double[]{estat, critInf, critSup, p, r};
    }

    public static String f(double v) {
        return String.format("%.4f", v);
    }
}
