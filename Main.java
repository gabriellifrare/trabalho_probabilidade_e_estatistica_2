import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int op = -1;
        while (op != 0) {
            System.out.println("Pressione enter para mostrar as opções.");
            s.nextLine();
            System.out.println("===== TRABALHO II - PROBABILIDADE E ESTATÍSTICA =====");
            System.out.println("A) Intervalos de confiança");
            System.out.println("1 - Média (variância conhecida)");
            System.out.println("2 - Média (variância desconhecida)");
            System.out.println("3 - Proporção");
            System.out.println("4 - Variância");
            System.out.println("B) Testes de hipóteses");
            System.out.println("5 - Uma média em relação a um valor padrão");
            System.out.println("6 - Duas médias (variâncias conhecidas)");
            System.out.println("7 - Duas médias (variâncias desconhecidas)");
            System.out.println("8 - Uma proporção em relação a um valor padrão");
            System.out.println("9 - Duas proporções");
            System.out.println("10 - Uma variância em relação a um valor padrão");
            System.out.println("11 - Homogeneidade entre duas variâncias");
            System.out.println("C) Erros e dimensionamento");
            System.out.println("12 - Erro tipo II (região de aceitação informada)");
            System.out.println("13 - Erro tipo II (região de aceitação obtida do alfa)");
            System.out.println("14 - Tamanho mínimo da amostra");
            System.out.println("D) Correlação e regressão linear");
            System.out.println("15 - Correlação de Pearson (r)");
            System.out.println("16 - Teste de hipótese para a correlação (informando r e n)");
            System.out.println("17 - Regressão linear simples (b0, b1, R² e previsão)");
            System.out.println("18 - Teste de hipótese para a inclinação da reta (beta1)");
            System.out.println("19 - Intervalo de confiança para a inclinação da reta (beta1)");
            System.out.println("0 - Sair");
            op = (int) lerNumero(s, "Escolha uma opção: ");
            System.out.println();
            if (op == 1) {
                double media = lerNumero(s, "Média amostral: ");
                double sigma = lerNumero(s, "Desvio padrão populacional: ");
                int n = (int) lerNumero(s, "Tamanho da amostra (n): ");
                double conf = lerNumero(s, "Nível de confiança (ex: 0.95 ou 95): ");
                IntervalosConfianca.mediaVarianciaConhecida(media, sigma, n, conf);
            } else if (op == 2) {
                double media = lerNumero(s, "Média amostral: ");
                double dp = lerNumero(s, "Desvio padrão amostral: ");
                int n = (int) lerNumero(s, "Tamanho da amostra (n): ");
                double conf = lerNumero(s, "Nível de confiança (ex: 0.95 ou 95): ");
                IntervalosConfianca.mediaVarianciaDesconhecida(media, dp, n, conf);
            } else if (op == 3) {
                double p = lerNumero(s, "Proporção amostral (ex: 0.4): ");
                int n = (int) lerNumero(s, "Tamanho da amostra (n): ");
                int N = (int) lerNumero(s, "Tamanho da população (N), ou 0 se for infinita/desconhecida: ");
                double conf = lerNumero(s, "Nível de confiança (ex: 0.95 ou 95): ");
                IntervalosConfianca.proporcao(p, n, N, conf);
            } else if (op == 4) {
                double s2 = lerNumero(s, "Variância amostral: ");
                int n = (int) lerNumero(s, "Tamanho da amostra (n): ");
                double conf = lerNumero(s, "Nível de confiança (ex: 0.95 ou 95): ");
                IntervalosConfianca.variancia(s2, n, conf);
            } else if (op == 5) {
                double media = lerNumero(s, "Média amostral: ");
                double mu0 = lerNumero(s, "Valor padrão da média (H0): ");
                int conhecida = (int) lerNumero(s, "A variância populacional é conhecida? (1 - sim, 2 - não): ");
                double dp = lerNumero(s, "Desvio padrão (populacional se conhecida, amostral se não): ");
                int n = (int) lerNumero(s, "Tamanho da amostra (n): ");
                double alfa = lerNumero(s, "Nível de significância (ex: 0.05 ou 5): ");
                int tipo = lerTipo(s);
                TestesHipoteses.testeMedia(media, mu0, dp, conhecida == 1, n, alfa, tipo);
            } else if (op == 6) {
                double m1 = lerNumero(s, "Média da amostra 1: ");
                double m2 = lerNumero(s, "Média da amostra 2: ");
                double d1 = lerNumero(s, "Desvio padrão populacional 1: ");
                double d2 = lerNumero(s, "Desvio padrão populacional 2: ");
                int n1 = (int) lerNumero(s, "Tamanho da amostra 1 (n1): ");
                int n2 = (int) lerNumero(s, "Tamanho da amostra 2 (n2): ");
                double alfa = lerNumero(s, "Nível de significância (ex: 0.05 ou 5): ");
                int tipo = lerTipo(s);
                TestesHipoteses.testeDuasMediasConhecidas(m1, m2, d1, d2, n1, n2, alfa, tipo);
            } else if (op == 7) {
                double m1 = lerNumero(s, "Média da amostra 1: ");
                double m2 = lerNumero(s, "Média da amostra 2: ");
                double d1 = lerNumero(s, "Desvio padrão amostral 1: ");
                double d2 = lerNumero(s, "Desvio padrão amostral 2: ");
                int n1 = (int) lerNumero(s, "Tamanho da amostra 1 (n1): ");
                int n2 = (int) lerNumero(s, "Tamanho da amostra 2 (n2): ");
                double alfa = lerNumero(s, "Nível de significância (ex: 0.05 ou 5): ");
                int tipo = lerTipo(s);
                TestesHipoteses.testeDuasMediasDesconhecidas(m1, m2, d1, d2, n1, n2, alfa, tipo);
            } else if (op == 8) {
                double p = lerNumero(s, "Proporção amostral (ex: 0.42): ");
                double p0 = lerNumero(s, "Valor padrão da proporção (H0): ");
                int n = (int) lerNumero(s, "Tamanho da amostra (n): ");
                double alfa = lerNumero(s, "Nível de significância (ex: 0.05 ou 5): ");
                int tipo = lerTipo(s);
                TestesHipoteses.testeProporcao(p, p0, n, alfa, tipo);
            } else if (op == 9) {
                double p1 = lerNumero(s, "Proporção amostral 1: ");
                int n1 = (int) lerNumero(s, "Tamanho da amostra 1 (n1): ");
                double p2 = lerNumero(s, "Proporção amostral 2: ");
                int n2 = (int) lerNumero(s, "Tamanho da amostra 2 (n2): ");
                double alfa = lerNumero(s, "Nível de significância (ex: 0.05 ou 5): ");
                int tipo = lerTipo(s);
                TestesHipoteses.testeDuasProporcoes(p1, n1, p2, n2, alfa, tipo);
            } else if (op == 10) {
                double s2 = lerNumero(s, "Variância amostral: ");
                double sigma2 = lerNumero(s, "Valor padrão da variância (H0): ");
                int n = (int) lerNumero(s, "Tamanho da amostra (n): ");
                double alfa = lerNumero(s, "Nível de significância (ex: 0.05 ou 5): ");
                int tipo = lerTipo(s);
                TestesHipoteses.testeVariancia(s2, sigma2, n, alfa, tipo);
            } else if (op == 11) {
                double v1 = lerNumero(s, "Variância amostral 1: ");
                double v2 = lerNumero(s, "Variância amostral 2: ");
                int n1 = (int) lerNumero(s, "Tamanho da amostra 1 (n1): ");
                int n2 = (int) lerNumero(s, "Tamanho da amostra 2 (n2): ");
                double alfa = lerNumero(s, "Nível de significância (ex: 0.05 ou 5): ");
                int tipo = lerTipo(s);
                TestesHipoteses.testeHomogeneidadeVariancias(v1, v2, n1, n2, alfa, tipo);
            } else if (op == 12) {
                System.out.println("Para limites infinitos use inf ou -inf");
                double mu1 = lerNumero(s, "Média verdadeira (sob H1): ");
                double sigma = lerNumero(s, "Desvio padrão populacional: ");
                int n = (int) lerNumero(s, "Tamanho da amostra (n): ");
                double a = lerNumero(s, "Limite inferior da região de aceitação: ");
                double b = lerNumero(s, "Limite superior da região de aceitação: ");
                ErrosAmostragem.erroTipoII(mu1, sigma, n, a, b);
            } else if (op == 13) {
                double mu0 = lerNumero(s, "Média sob H0: ");
                double mu1 = lerNumero(s, "Média verdadeira (sob H1): ");
                double sigma = lerNumero(s, "Desvio padrão populacional: ");
                int n = (int) lerNumero(s, "Tamanho da amostra (n): ");
                double alfa = lerNumero(s, "Nível de significância (ex: 0.05 ou 5): ");
                int tipo = lerTipo(s);
                ErrosAmostragem.erroTipoIIPorAlfa(mu0, mu1, sigma, n, alfa, tipo);
            } else if (op == 14) {
                double mu0 = lerNumero(s, "Média sob H0: ");
                double mu1 = lerNumero(s, "Média sob H1: ");
                double sigma = lerNumero(s, "Desvio padrão populacional: ");
                double alfa = lerNumero(s, "Nível de significância - alfa (ex: 0.05 ou 5): ");
                double beta = lerNumero(s, "Probabilidade do erro tipo II - beta (ex: 0.1 ou 10): ");
                int tipo = lerTipo(s);
                ErrosAmostragem.tamanhoAmostra(mu0, mu1, sigma, alfa, beta, tipo);
            } else if (op == 15) {
                int n = (int) lerNumero(s, "Quantidade de pares (n): ");
                double[] x = lerVetor(s, "X", n);
                double[] y = lerVetor(s, "Y", n);
                Regressao.correlacao(x, y);
            } else if (op == 16) {
                double r = lerNumero(s, "Coeficiente de correlação amostral (r): ");
                int n = (int) lerNumero(s, "Tamanho da amostra (n): ");
                double alfa = lerNumero(s, "Nível de significância (ex: 0.05 ou 5): ");
                int tipo = lerTipo(s);
                Regressao.testeCorrelacao(r, n, alfa, tipo);
            } else if (op == 17) {
                int n = (int) lerNumero(s, "Quantidade de pares (n): ");
                double[] x = lerVetor(s, "X", n);
                double[] y = lerVetor(s, "Y", n);
                Regressao.regressaoLinear(x, y);
                int prever = (int) lerNumero(s, "Deseja prever Y para um valor de X? (1 - sim, 2 - não): ");
                if (prever == 1) {
                    double x0 = lerNumero(s, "Valor de X: ");
                    Regressao.previsao(x, y, x0);
                }
            } else if (op == 18) {
                int n = (int) lerNumero(s, "Quantidade de pares (n): ");
                double[] x = lerVetor(s, "X", n);
                double[] y = lerVetor(s, "Y", n);
                double alfa = lerNumero(s, "Nível de significância (ex: 0.05 ou 5): ");
                int tipo = lerTipo(s);
                Regressao.testeInclinacao(x, y, alfa, tipo);
            } else if (op == 19) {
                int n = (int) lerNumero(s, "Quantidade de pares (n): ");
                double[] x = lerVetor(s, "X", n);
                double[] y = lerVetor(s, "Y", n);
                double conf = lerNumero(s, "Nível de confiança (ex: 0.95 ou 95): ");
                Regressao.intervaloInclinacao(x, y, conf);
            } else if (op != 0) {
                System.out.println("Opção inválida.\n");
            }
        }
    }

    public static int lerTipo(Scanner s) {
        System.out.println("Tipo do teste:");
        System.out.println("1 - Bilateral");
        System.out.println("2 - Unilateral à esquerda");
        System.out.println("3 - Unilateral à direita");
        return (int) lerNumero(s, "Escolha: ");
    }

    public static double[] lerVetor(Scanner s, String nome, int n) {
        double[] v = new double[n];
        for (int i = 0; i < n; i++) {
            v[i] = lerNumero(s, "Informe o " + (i + 1) + "º valor de " + nome + ": ");
        }
        return v;
    }

    public static double lerNumero(Scanner s, String texto) {
        System.out.println(texto);
        return converter(s.nextLine());
    }

    public static double converter(String entrada) {
        entrada = entrada.trim().toLowerCase();
        if (entrada.equals("inf")) {
            return Double.POSITIVE_INFINITY;
        }
        if (entrada.equals("-inf")) {
            return Double.NEGATIVE_INFINITY;
        }
        return Double.parseDouble(entrada.replace(',', '.'));
    }
}