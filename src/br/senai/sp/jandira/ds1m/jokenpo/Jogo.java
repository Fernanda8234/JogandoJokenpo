package br.senai.sp.jandira.ds1m.jokenpo;
import java.util.Random;
import java.util.Scanner;

public class Jogo {
    int pedra;
    int papel;
    int tesoura;
    int jogador;
    int computador;
    String escolha;
    String escolhaComputador;
    String jogarNovamente;

    public void criarVariaveis() {
        pedra = 1;
        papel = 2;
        tesoura = 3;
    }

    public void obterDados() {
        Scanner leitor = new Scanner(System.in);
        System.out.println("-----------------------------");
        System.out.println("Vamos jogar jokenpô");
        System.out.println("-----------------------------");
        System.out.println("Escolha uma opção:");
        System.out.println("(1) Pedra");
        System.out.println("(2) Papel");
        System.out.println("(3) Tesoura");
        System.out.println("-----------------------------");
        System.out.print("Digite a sua escolha: ");

        jogador = leitor.nextInt();

        if (jogador == 1) {
            escolha = ("Pedra");
        }
        if (jogador == 2) {
            escolha = ("Papel");
        }
        ;
        if (jogador == 3) {
            escolha = ("Tesoura");
        }
        exibirResultado();
    }


    public void obterEscolhaComputador() {
        Random random = new Random();
        computador = random.nextInt(3) + 1;
        if (computador == 1) {
            escolhaComputador = ("Pedra");
        }
        if (computador == 2) {
            escolhaComputador = ("Papel");
        }
        if (computador == 3) {
            escolhaComputador = ("Tesoura");
        }
    }

    public void exibirResultado() {
        obterEscolhaComputador();
        System.out.println("");
        System.out.println("Você escolheu: " + escolha);
        System.out.println("O computador escolheu: " + escolhaComputador);
        System.out.println("");

        if (jogador == computador) {
            System.out.println("* * * Empate * * *");
        } else if ((jogador == 1 && computador == 3) || // Pedra vence tesoura
                   (jogador == 2 && computador == 1) || // Papel vence pedra
                  (jogador == 3 && computador == 2)) { // Tesoura vence papel
            System.out.println("* * * Você venceu * * *");
        } else {
            System.out.println("* * * O computador ganhou * * *");
        }
        System.out.println("");
        jogarNovamente();
    }

    public void jogarNovamente() {
        Scanner leitor = new Scanner(System.in);

        System.out.println("Deseja jogar novamente? (s/n)");
        jogarNovamente = leitor.next();
        if (jogarNovamente.equals("s")) {
            obterDados();
        } else {
            System.out.println("Até mais!!");
        }
    }
}