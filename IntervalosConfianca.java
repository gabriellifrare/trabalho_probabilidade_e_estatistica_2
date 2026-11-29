public class IntervalosConfianca {
    public static double[] mediaVarianciaConhecida(double media, double sigma, int n, double confianca) {
        confianca = Distribuicoes.nivel(confianca);
        double alfa = 1 - confianca;
        double z = Distribuicoes.normalInversa(1 - alfa / 2);
        double margem = z * sigma / Math.sqrt(n);
        return resultado("IC para média (variância conhecida)", "Distribuição escolhida: Z (valor crítico = " + f(z) + ")", media, margem, confianca);
    }

    public static double[] mediaVarianciaDesconhecida(double media, double s, int n, double confianca) {
        confianca = Distribuicoes.nivel(confianca);
        double alfa = 1 - confianca;
        double margem;
        String info;
        if (n >= 30) {
            double z = Distribuicoes.normalInversa(1 - alfa / 2);
            margem = z * s / Math.sqrt(n);
            info = "Distribuição escolhida: Z, pois n >= 30 (valor crítico = " + f(z) + ")";
        } else {
            double t = Distribuicoes.tInversa(1 - alfa / 2, n - 1);
            margem = t * s / Math.sqrt(n);
            info = "Distribuição escolhida: t de Student, pois n < 30 (gl = " + (n - 1) + ", valor crítico = " + f(t) + ")";
        }
        return resultado("IC para média (variância desconhecida)", info, media, margem, confianca);
    }

    public static double[] proporcao(double p, int n, int N, double confianca) {
        confianca = Distribuicoes.nivel(confianca);
        double alfa = 1 - confianca;
        double z = Distribuicoes.normalInversa(1 - alfa / 2);
        double erro = Math.sqrt(p * (1 - p) / n);
        String info = "Distribuição escolhida: Z (valor crítico = " + f(z) + ")";
        if (N > 0 && N < 20 * n) {
            erro = erro * Math.sqrt((double) (N - n) / (N - 1));
            info = info + "\nN < 20n: foi usado o fator de correção para população finita";
        }
        if (n * p < 5 || n * (1 - p) < 5) {
            info = info + "\nAtenção: n*p ou n*(1-p) menor que 5, a aproximação pela normal pode não ser boa";
        }
        return resultado("IC para proporção", info, p, z * erro, confianca);
    }

    public static double[] variancia(double s2, int n, double confianca) {
        confianca = Distribuicoes.nivel(confianca);
        double alfa = 1 - confianca;
        double chiInf = Distribuicoes.quiQuadradoInversa(alfa / 2, n - 1);
        double chiSup = Distribuicoes.quiQuadradoInversa(1 - alfa / 2, n - 1);
        double inferior = (n - 1) * s2 / chiSup;
        double superior = (n - 1) * s2 / chiInf;
        double margem = (superior - inferior) / 2;
        String info = "Distribuição escolhida: Qui-quadrado (gl = " + (n - 1) + ", valores críticos = " + f(chiInf) + " e " + f(chiSup) + ")";
        System.out.println("IC para variância");
        System.out.println(info);
        System.out.println("Estimativa pontual: " + f(s2));
        System.out.println("Margem de erro: " + f(margem));
        System.out.println("Limite inferior: " + f(inferior));
        System.out.println("Limite superior: " + f(superior));
        System.out.println();
        return new double[]{s2, margem, inferior, superior};
    }

    public static double[] resultado(String titulo, String info, double estimativa, double margem, double confianca) {
        System.out.println(titulo + " - confiança de " + (confianca * 100) + "%");
        System.out.println(info);
        System.out.println("Estimativa pontual: " + f(estimativa));
        System.out.println("Margem de erro: " + f(margem));
        System.out.println("Limite inferior: " + f(estimativa - margem));
        System.out.println("Limite superior: " + f(estimativa + margem));
        System.out.println();
        return new double[]{estimativa, margem, estimativa - margem, estimativa + margem};
    }

    public static String f(double v) {
        return String.format("%.4f", v);
    }
}
