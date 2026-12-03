import java.util.Random;
import java.util.Scanner;

public class TrabalhoFinal {
    private Scanner sc;
    char[][] vetor;
    private int linhas;
    private int colunas;
    private char corJogador;
    private char corComputador;
    // cores que o jogador pode escolher
    char vermelho = 'V';
    char azul = 'A';
    Random sorteio = new Random();

    // construtor
    public TrabalhoFinal() {
        sc = new Scanner(System.in);
        this.linhas = 6;
        this.colunas = 7;
        char vetor[][] = new char[linhas][colunas];
        this.vetor = vetor;

        iniciarJogo();
    }

    private void inicializarTabuleiro() {
        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                vetor[i][j] = 'B';

            }
        }
    }

    private void imprimirTabuleiro() {
        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                System.err.print(vetor[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    // nao poe no main pq ja estou chamando em primeira jogada
    private char escolherCor() {
        char cor;

        do {
            System.out.println("Para iniciar de quem irá começar a partida, escolha uma cor (V= vermelho, A= azul)");
            cor = sc.next().charAt(0);
            cor = Character.toUpperCase(cor);
            switch (cor) {
                case 'A':
                    System.out.println("Você escolheu a cor azul ");
                    corJogador = 'A';
                    corComputador = 'V';
                    break;
                case 'V':
                    System.out.println("Você escolheu a cor vermelha ");
                    corJogador = 'V';
                    corComputador = 'A';
                    break;

                default:
                    System.out.println("Cor inválida");
                    break;
            }
            // o loop vai rodar enquanto ele digitar uma cor invalida, quando ele digitar
            // certo cai fora do loop
        } while (cor != 'A' && cor != 'V');
        return cor;
    }

    // nao poe no main pq ja estou chamando em primeira jogada
    private char sortear() {
        char corQuefoiSorteada = ' ';
        // aqui gera o random e guarda na variavel resultado pra comparar depois
        int resultado = sorteio.nextInt(2);
        if (resultado == 0) {
            corQuefoiSorteada = 'A';
        } else if (resultado == 1) {
            corQuefoiSorteada = 'V';
        }
        return corQuefoiSorteada;
    }

    private boolean verificarPrimeiraJogada() {
        char cor = escolherCor();
        char corSorteada = sortear();
        boolean primeiraJogda = false;
        if (cor == corSorteada) {
            System.out.println("Jogador começa");
            primeiraJogda = true;
        } else {

            System.out.println("Computador começa");
            primeiraJogda = false;
        }
        return primeiraJogda;
    }

    private void jogadaJogador() {
        int coluna;
        do {
            System.out.println("Escolha uma coluna para jogar de 0 até 6");
            coluna = sc.nextInt();

            if (coluna < 0 || coluna > 6) {
                System.out.println("Coluna inválida, escolha novamente entre coluna 0 e 6");
            }

            else if (colunaCheia(coluna)) {
                System.out.println("coluna cheia, escolha outra");

            }
        } while (coluna < 0 || coluna > 6 || colunaCheia(coluna));

        if (coluna >= 0 && coluna <= 6) {
            // as jogadas são de baixo pra cima e aqui verifica as linhas, assim ve a ultima
            // posicçao livre
            for (int i = 5; i >= 0; i--) {
                // verifica se a posição na linha esta livre
                if (vetor[i][coluna] == 'B') {
                    vetor[i][coluna] = corJogador;
                    break;
                }
            }
        }
        imprimirTabuleiro();
    }

    private int jogadaComputador() {
        int coluna;
        do {
            coluna = sorteio.nextInt(7);
        } while (colunaCheia(coluna));

        if (coluna >= 0 && coluna <= 6) {
            // as jogadas são de baixo pra cima e aqui verifica as linhas, assim ve a ultima
            // posicçao livre
            for (int i = 5; i >= 0; i--) {
                // verifica se a posição na linha esta livre
                if (vetor[i][coluna] == 'B') {
                    vetor[i][coluna] = corComputador;
                    break;
                }
            }
        }
        imprimirTabuleiro();
        return coluna;
    }

    private boolean quemJoga() {
        boolean jogador = verificarPrimeiraJogada();
        if (jogador == true) {
        } else {
        }
        return jogador;
    }

    private boolean verificarVitoriaHorizontal() {
        for (int i = 0; i < linhas; i++) {
            // conta j= 0 até 3 para formar uma sequencia de 4 seguidos(4 posiçoes)
            for (int j = 0; j <= 3; j++) {
                if (vetor[i][j] != 'B' &&
                        vetor[i][j] == vetor[i][j + 1] &&
                        vetor[i][j + 1] == vetor[i][j + 2] &&
                        vetor[i][j + 2] == vetor[i][j + 3]) {
                    return true;
                }

            }
        }
        return false;
    }

    private boolean verificarVitoriaVertical() {
        // tem que ser menor ou igual a 2 por que so tem 5 linhas, se i=3 e somar +3 vai
        // dar, mas linha 6 não existe
        for (int i = 0; i <= 2; i++) {
            for (int j = 0; j < colunas; j++) {
                if (vetor[i][j] != 'B' &&
                        vetor[i][j] == vetor[i + 1][j] &&
                        vetor[i + 1][j] == vetor[i + 2][j] &&
                        vetor[i + 2][j] == vetor[i + 3][j]) {
                    return true;
                }

            }
        }
        return false;
    }

    private boolean verificarVitoriaDiagonalDireita() {
        for (int i = 0; i <= 2; i++) {
            for (int j = 0; j <= 3; j++) {
                if (vetor[i][j] != 'B' &&
                        vetor[i][j] == vetor[i + 1][j + 1] &&
                        vetor[i + 1][j + 1] == vetor[i + 2][j + 2] &&
                        vetor[i + 2][j + 2] == vetor[i + 3][j + 3]) {
                    return true;

                }
            }
        }
        return false;
    }

    private boolean verificarVitoriaDiagonalEsquerda() {
        for (int i = 0; i <= 2; i++) {
            for (int j = 3; j <= 6; j++) {
                if (vetor[i][j] != 'B' &&
                        vetor[i][j] == vetor[i + 1][j - 1] &&
                        vetor[i + 1][j - 1] == vetor[i + 2][j - 2] &&
                        vetor[i + 2][j - 2] == vetor[i + 3][j - 3]) {
                    return true;

                }
            }
        }
        return false;
    }

    private boolean verificarVitoria() {
        if (verificarVitoriaHorizontal()) {
            return true;
        } else if (verificarVitoriaVertical()) {
            return true;
        } else if (verificarVitoriaDiagonalDireita()) {
            return true;
        } else if (verificarVitoriaDiagonalEsquerda()) {
            return true;
        }

        return false;
    }

    // tem b empate retorno
    // sim não false
    // nao sim true
    private boolean verificarempate() {
        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                if (vetor[i][j] == 'B') {
                    return false;
                }
            }
        }
        return true;
    }

    private void jogarPartida() {
        boolean quemComeca = quemJoga();
        boolean empate = verificarempate();
        boolean vitoria = verificarVitoria();

        while (empate == false && vitoria == false) {
            if (quemComeca == true) {
                jogadaJogador();
            } else {
                jogadaComputador();

            }
            // atualizações depois de cada jogada
            vitoria = verificarVitoria();
            empate = verificarempate();
            // aqui troca a vez depois de cada jogada

            if (vitoria) {
                if (quemComeca == true) {
                    System.out.println("Jogador venceu!");

                } else {
                    System.out.println("Computador venceu!");
                }
                break;
            }

            if (empate) {
                System.out.println("Deu empate!");
                break;
            }

            // trocas de vez caso o jogo continue
            quemComeca = !quemComeca;
        }

    }

    private boolean colunaCheia(int coluna) {
        if (vetor[0][coluna] != 'B') {
            return true;
        }
        return false;
    }

    private boolean jogarNovamente() {
        char resposta;

        do {
            System.out.println("Deseja jogar novamente? digite S para sim ou N para não");

            resposta = Character.toUpperCase(sc.next().charAt(0));

            if (resposta != 'S' && resposta != 'N') {
                System.out.println("Resposta inválida, digite apenas S ou N");
            }
        } while (resposta != 'S' && resposta != 'N');
        return resposta == 'S';

    }

    private void iniciarJogo() {
        do {
            inicializarTabuleiro();
            imprimirTabuleiro();
            jogarPartida();
        } while (jogarNovamente());

    }

    public static void main(String[] args) {
        new TrabalhoFinal();
    }

}
