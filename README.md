Olá, professor!

Neste repositório está o Trabalho II de Probabilidade e Estatística, desenvolvido em Java.


======= ARQUIVOS E COMO EXECUTAR =======

Os arquivos são: Distribuicoes.java (distribuições), IntervalosConfianca.java (parte A), TestesHipoteses.java (parte B), ErrosAmostragem.java (parte C), Regressao.java (correlação e regressão linear) e Main.java (programa que pede os valores pelo teclado).

Para executar no VS Code (com o Extension Pack for Java instalado), abra a pasta do projeto no VS Code (Arquivo > Abrir Pasta), mantendo todos os arquivos .java juntos na mesma pasta. Depois abra o arquivo Main.java e clique em Run ou use Ctrl+F5. Se o botão Run executar pelo Debug Console (que não aceita digitação), altere a configuração java.debug.settings.console para integratedTerminal.

O Main mostra um menu com todos os problemas, o usuário escolhe o número do problema e digita os valores que forem pedidos (aceita ponto ou vírgula nos decimais; nos limites do erro tipo II pode digitar inf ou -inf). Ao iniciar e a cada volta ao menu, pressione Enter para mostrar as opções. Para encerrar, digite 0. Para usar as funções em outro programa, basta deixar os arquivos na mesma pasta e chamá-las pelo nome da classe.


======= FUNCIONALIDADES IMPLEMENTADAS =======

Foram implementados intervalos de confiança para média (com variância conhecida e desconhecida), proporção e variância; testes de hipóteses para uma média, duas médias (variâncias conhecidas e desconhecidas), uma proporção, duas proporções, uma variância e homogeneidade entre duas variâncias; o cálculo da probabilidade do erro tipo II (beta) e do tamanho mínimo da amostra; e correlação e regressão linear simples (coeficiente de correlação de Pearson, teste de hipótese para a correlação, reta de mínimos quadrados, coeficiente de determinação R², previsão e inferência sobre a inclinação da reta). Todas as funções permitem informar o nível de confiança ou de significância (como 0.95 ou 95, 0.05 ou 5) e, nos testes, escolher entre teste bilateral (tipo 1), unilateral à esquerda (tipo 2) e unilateral à direita (tipo 3). A distribuição é escolhida automaticamente: Z quando a variância é conhecida ou n >= 30, t de Student quando a variância é desconhecida e n < 30, qui-quadrado para variância e F para a homogeneidade entre variâncias. Os intervalos de confiança e os testes de hipóteses são funcionalidades separadas.


======= BIBLIOTECAS E DEPENDÊNCIAS =======

Nenhuma biblioteca externa é necessária, apenas o JDK (Java) instalado e o VS Code com o Extension Pack for Java. As distribuições Z, t, qui-quadrado e F foram implementadas no arquivo Distribuicoes.java. A função normal é a mesma usada nas Questões 17, 18 e 19 do Trabalho I.


======= FUNÇÕES DE INTERVALO DE CONFIANÇA (classe IntervalosConfianca) =======

Todas imprimem o resultado e retornam um vetor double[] com quatro valores: estimativa pontual, margem de erro, limite inferior e limite superior.

mediaVarianciaConhecida(media, sigma, n, confianca) calcula o intervalo para a média quando o desvio padrão populacional é conhecido, usando Z. Recebe a média amostral, o desvio padrão populacional, o tamanho da amostra e o nível de confiança.

mediaVarianciaDesconhecida(media, s, n, confianca) calcula o intervalo para a média quando a variância é desconhecida, usando Z se n >= 30 e t de Student se n < 30. Recebe a média amostral, o desvio padrão amostral, n e a confiança.

proporcao(p, n, N, confianca) calcula o intervalo para a proporção usando Z. Recebe a proporção amostral, n, o tamanho da população N e a confiança. Se N < 20n, usa o fator de correção para população finita; se a população for infinita ou desconhecida, informe N = 0.

variancia(s2, n, confianca) calcula o intervalo para a variância usando qui-quadrado com n - 1 graus de liberdade. Recebe a variância amostral, n e a confiança. Como esse intervalo não é simétrico, a margem de erro retornada é (limite superior - limite inferior) / 2.


======= FUNÇÕES DE TESTE DE HIPÓTESES (classe TestesHipoteses) =======

Todas imprimem H0 e H1 (montadas a partir do valor padrão e do tipo de teste informados), a distribuição utilizada, a estatística de teste, o valor crítico, o p-valor e a conclusão. Também retornam um vetor double[] com: estatística de teste, valor crítico inferior, valor crítico superior, p-valor e 1 se rejeita H0 (0 se não rejeita). O valor crítico que não se aplica ao tipo do teste vem como NaN.

testeMedia(media, mu0, desvio, varianciaConhecida, n, significancia, tipo) testa uma média em relação a um valor padrão. Recebe a média amostral, o valor padrão mu0, o desvio padrão (populacional se a variância é conhecida, amostral se não), true ou false indicando se a variância é conhecida, n, a significância e o tipo do teste.

testeDuasMediasConhecidas(m1, m2, sigma1, sigma2, n1, n2, significancia, tipo) compara duas médias com variâncias conhecidas, usando Z. Recebe as duas médias, os dois desvios padrão populacionais, os dois tamanhos de amostra, a significância e o tipo.

testeDuasMediasDesconhecidas(m1, m2, s1, s2, n1, n2, significancia, tipo) compara duas médias com variâncias desconhecidas. Recebe as duas médias, os dois desvios padrão amostrais, os tamanhos, a significância e o tipo. Se n1 e n2 forem >= 30, usa Z. Caso contrário, usa t de Student: primeiro faz o teste F para ver se as variâncias são iguais; se forem, usa a variância combinada (gl = n1 + n2 - 2), se não, usa o gl aproximado de Welch.

testeProporcao(p, p0, n, significancia, tipo) testa uma proporção em relação a um valor padrão p0, usando Z. Recebe a proporção amostral, p0, n, a significância e o tipo.

testeDuasProporcoes(p1, n1, p2, n2, significancia, tipo) compara duas proporções, usando Z com a proporção combinada. Recebe as duas proporções amostrais, os dois tamanhos, a significância e o tipo.

testeVariancia(s2, sigma2, n, significancia, tipo) testa uma variância em relação a um valor padrão, usando qui-quadrado. Recebe a variância amostral, o valor padrão sigma2, n, a significância e o tipo.

testeHomogeneidadeVariancias(s2_1, s2_2, n1, n2, significancia, tipo) testa se duas variâncias são iguais, usando F (estatística s2_1 / s2_2). Recebe as duas variâncias amostrais, os dois tamanhos, a significância e o tipo.


======= FUNÇÕES DE ERRO TIPO II E TAMANHO DA AMOSTRA (classe ErrosAmostragem) =======

erroTipoII(mu1, sigma, n, limInf, limSup) calcula o beta (probabilidade do erro tipo II) usando a distribuição normal, quando a região de aceitação da média amostral já é conhecida. Recebe a média verdadeira mu1 (sob H1), o desvio padrão populacional, n e os limites inferior e superior da região de aceitação (para teste unilateral use Double.NEGATIVE_INFINITY ou Double.POSITIVE_INFINITY no limite que não existe). Imprime e retorna o beta.

erroTipoIIPorAlfa(mu0, mu1, sigma, n, alfa, tipo) faz o mesmo cálculo, mas obtém a região de aceitação a partir da média de H0 (mu0), do nível de significância alfa e do tipo do teste. Retorna o beta.

tamanhoAmostra(mu0, mu1, sigma, alfa, beta, tipo) calcula o tamanho mínimo da amostra para os erros alfa e beta definidos. Recebe a média sob H0, a média sob H1, o desvio padrão populacional, alfa, beta e o tipo. Retorna o n mínimo, arredondado para cima.


======= FUNÇÕES DE CORRELAÇÃO E REGRESSÃO LINEAR (classe Regressao) =======

Nestas funções, x e y são vetores double[] de mesmo tamanho, com os pares de observações (x[i], y[i]). Os testes usam a distribuição t de Student com n - 2 graus de liberdade e supõem que X e Y têm distribuição normal e que a relação entre elas é linear.

correlacao(x, y) calcula o coeficiente de correlação linear de Pearson (r) e classifica a correlação (positiva ou negativa, fraca, moderada ou forte). Retorna r.

testeCorrelacao(r, n, significancia, tipo) testa H0: rho = 0 contra H1: rho != 0 (tipo 1), rho < 0 (tipo 2) ou rho > 0 (tipo 3). Recebe o coeficiente de correlação amostral r, o tamanho da amostra n, a significância e o tipo. Imprime e retorna o mesmo vetor das funções de teste de hipóteses (estatística, crítico inferior, crítico superior, p-valor e 1 se rejeita H0 / 0 se não rejeita).

regressaoLinear(x, y) ajusta a reta de mínimos quadrados Y = b0 + b1 * X. Imprime b0, b1, a equação da reta, SQTot, SQE, o coeficiente de determinação R² e r. Retorna um vetor double[] com: b0, b1, SQTot, SQE, R² e r.

previsao(x, y, x0) usa a reta ajustada para prever o valor de Y para o valor x0 de X. Imprime e retorna o Y previsto.

testeInclinacao(x, y, significancia, tipo) testa H0: beta1 = 0 contra H1: beta1 != 0 (tipo 1), beta1 < 0 (tipo 2) ou beta1 > 0 (tipo 3), com t = b1 / Sb1. Recebe os vetores, a significância e o tipo. Retorna o mesmo vetor das funções de teste de hipóteses.

intervaloInclinacao(x, y, confianca) calcula o intervalo de confiança para a inclinação beta1 (b1 +- t * Sb1) e informa se o intervalo inclui o zero (se não incluir, rejeita-se H0: beta1 = 0). Retorna um vetor double[] com: estimativa pontual, margem de erro, limite inferior e limite superior.

Funções auxiliares da classe: coeficientes(x, y) devolve {b0, b1, SQTot, SQE, R², r} sem imprimir, erroPadraoB1(x, y) devolve o erro padrão de b1 e classificar(r) devolve o texto da classificação da correlação.


======= FUNÇÕES AUXILIARES (classe Distribuicoes) =======

São usadas pelas demais funções: normal(z), normalInversa(p), tAcumulada(t, gl), tInversa(p, gl), quiQuadradoAcumulada(x, gl), quiQuadradoInversa(p, gl), fAcumulada(f, gl1, gl2) e fInversa(p, gl1, gl2). As funções acumuladas devolvem a probabilidade à esquerda do valor e as inversas devolvem o valor crítico com área p à esquerda.


======= EXEMPLOS DE UTILIZAÇÃO =======

Intervalo de confiança de 95% para a média, com média 50, desvio padrão amostral 8 e n = 16 (usa t de Student): IntervalosConfianca.mediaVarianciaDesconhecida(50, 8, 16, 0.95);

Intervalo de confiança de 95% para a proporção 0.4, com n = 100 e população de 1000 elementos (aplica a correção, pois N < 20n): IntervalosConfianca.proporcao(0.4, 100, 1000, 0.95);

Intervalo de confiança de 95% para uma variância amostral 16 com n = 20: IntervalosConfianca.variancia(16, 20, 0.95);

Teste bilateral, com 5% de significância, para saber se a média é 50, sendo a média amostral 52, o desvio padrão amostral 8 e n = 16: TestesHipoteses.testeMedia(52, 50, 8, false, 16, 0.05, 1);

Teste unilateral à direita para duas médias com variâncias conhecidas: TestesHipoteses.testeDuasMediasConhecidas(105, 100, 10, 12, 40, 50, 0.05, 3);

Teste bilateral para duas proporções (0.45 com n = 200 e 0.35 com n = 250): TestesHipoteses.testeDuasProporcoes(0.45, 200, 0.35, 250, 0.05, 1);

Teste de homogeneidade entre duas variâncias (16 com n = 12 e 9 com n = 10): TestesHipoteses.testeHomogeneidadeVariancias(16, 9, 12, 10, 0.05, 1);

Probabilidade do erro tipo II com região de aceitação entre 48 e 52, média verdadeira 53, desvio padrão 5 e n = 25: ErrosAmostragem.erroTipoII(53, 5, 25, 48, 52);

Tamanho mínimo da amostra para testar H0: mu = 50 contra mu = 53 (unilateral), com desvio padrão 5, alfa de 5% e beta de 10%: ErrosAmostragem.tamanhoAmostra(50, 53, 5, 0.05, 0.10, 3);

Correlação de Pearson entre x = {2, 4, 5, 5, 6, 8} e y = {1, 9, 7, 7, 5, 13} (r = 0,8): double[] x = {2, 4, 5, 5, 6, 8}; double[] y = {1, 9, 7, 7, 5, 13}; Regressao.correlacao(x, y);

Teste bilateral, com 5% de significância, para a correlação r = 0,66 obtida em uma amostra de n = 12: Regressao.testeCorrelacao(0.66, 12, 0.05, 1);

Regressão linear simples com os vetores x e y acima, e previsão de Y para X = 10: Regressao.regressaoLinear(x, y); Regressao.previsao(x, y, 10);

Teste bilateral, com 5% de significância, para a inclinação da reta, e intervalo de confiança de 95% para a inclinação: Regressao.testeInclinacao(x, y, 0.05, 1); Regressao.intervaloInclinacao(x, y, 0.95);

Ficamos à disposição para quaisquer dúvidas!
