public class ErrosAmostragem {
    public static double erroTipoII(double mu1, double sigma, int n, double limInf, double limSup) {
        double ep = sigma / Math.sqrt(n);
        double beta = Distribuicoes.normal((limSup - mu1) / ep) - Distribuicoes.normal((limInf - mu1) / ep);
        System.out.println("Erro tipo II");
        System.out.println("Região de aceitação: " + f(limInf) + " < média amostral < " + f(limSup));
        System.out.println("Beta (erro tipo II): " + f(beta));
        System.out.println("Poder do teste (1 - beta): " + f(1 - beta));
        System.out.println();
        return beta;
    }

    public static double erroTipoIIPorAlfa(double mu0, double mu1, double sigma, int n, double alfa, int tipo) {
        alfa = Distribuicoes.nivel(alfa);
        double ep = sigma / Math.sqrt(n);
        double limInf = Double.NEGATIVE_INFINITY;
        double limSup = Double.POSITIVE_INFINITY;
        if (tipo == 1) {
            double z = Distribuicoes.normalInversa(1 - alfa / 2);
            limInf = mu0 - z * ep;
            limSup = mu0 + z * ep;
        } else if (tipo == 2) {
            double z = Distribuicoes.normalInversa(1 - alfa);
            limInf = mu0 - z * ep;
        } else {
            double z = Distribuicoes.normalInversa(1 - alfa);
            limSup = mu0 + z * ep;
        }
        return erroTipoII(mu1, sigma, n, limInf, limSup);
    }

    public static int tamanhoAmostra(double mu0, double mu1, double sigma, double alfa, double beta, int tipo) {
        alfa = Distribuicoes.nivel(alfa);
        beta = Distribuicoes.nivel(beta);
        double za;
        if (tipo == 1) {
            za = Distribuicoes.normalInversa(1 - alfa / 2);
        } else {
            za = Distribuicoes.normalInversa(1 - alfa);
        }
        double zb = Distribuicoes.normalInversa(1 - beta);
        double n = Math.pow((za + zb) * sigma / (mu1 - mu0), 2);
        int nMin = (int) Math.ceil(n);
        System.out.println("Tamanho mínimo da amostra");
        System.out.println("z(alfa) = " + f(za) + " e z(beta) = " + f(zb));
        System.out.println("n calculado: " + f(n));
        System.out.println("n mínimo: " + nMin);
        System.out.println();
        return nMin;
    }

    public static String f(double v) {
        return String.format("%.4f", v);
    }
}
