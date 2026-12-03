# Lig 4 (Connect Four) no terminal, em Java

Jogo de Lig 4 contra o computador, jogado no terminal. Trabalho final da disciplina de Introdução à Programação (FURB, 1º semestre).

## Como funciona

- Tabuleiro de 6 linhas por 7 colunas, guardado numa matriz `char[][]`
- Um sorteio decide quem começa, e o jogador escolhe a sua cor (vermelho ou azul)
- O computador escolhe colunas aleatórias que ainda não estão cheias
- O programa verifica vitória na horizontal, na vertical e nas duas diagonais, além do empate
- Validação da entrada (coluna inválida ou cheia) e opção de jogar novamente

## Como executar

Requer JDK instalado. Na raiz do projeto:

```bash
javac -d out src/TrabalhoFinal.java
java -cp out TrabalhoFinal
```

## Tecnologias

Java (matrizes, laços, métodos, `Scanner` e `Random`)
