import java.util.Scanner;
import java.io.*;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite a quantidade de alunos: ");
        int N = input.nextInt();
        input.nextLine();

        String[] nomes = new String[N];
        double[][] notas = new double[N][2];
        double[] medias = new double[N];

        for (int i = 0; i < N; i++) {
            System.out.print("Nome do aluno " + (i + 1) + ": ");
            nomes[i] = input.nextLine();
            System.out.print("Nota 1 de " + nomes[i] + ": ");
            notas[i][0] = input.nextDouble();
            System.out.print("Nota 2 de " + nomes[i] + ": ");
            notas[i][1] = input.nextDouble();
            input.nextLine();
            medias[i] = (notas[i][0] + notas[i][1]) / 2;
        }

        double maiorNota = notas[0][0];
        double menorNota = notas[0][0];
        String alunoMaiorNota = nomes[0];
        String alunoMenorNota = nomes[0];

        double maiorMedia = medias[0];
        double menorMedia = medias[0];
        String alunoMaiorMedia = nomes[0];
        String alunoMenorMedia = nomes[0];

        double somaMedias = 0;

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < 2; j++) {
                if (notas[i][j] > maiorNota) {
                    maiorNota = notas[i][j];
                    alunoMaiorNota = nomes[i];
                }
                if (notas[i][j] < menorNota) {
                    menorNota = notas[i][j];
                    alunoMenorNota = nomes[i];
                }
            }
            if (medias[i] > maiorMedia) {
                maiorMedia = medias[i];
                alunoMaiorMedia = nomes[i];
            }
            if (medias[i] < menorMedia) {
                menorMedia = medias[i];
                alunoMenorMedia = nomes[i];
            }
            somaMedias += medias[i];
        }

        double mediaGeral = somaMedias / N;

        System.out.println("\nNome e notas de cada aluno:");
        for (int i = 0; i < N; i++) {
            System.out.printf("%s - Nota 1: %.2f, Nota 2: %.2f\n", nomes[i], notas[i][0], notas[i][1]);
        }

        System.out.println("\nMédia de cada aluno:");
        for (int i = 0; i < N; i++) {
            System.out.printf("%s - Média: %.2f\n", nomes[i], medias[i]);
        }

        System.out.printf("\nMaior nota: %.2f - Aluno: %s\n", maiorNota, alunoMaiorNota);
        System.out.printf("Menor nota: %.2f - Aluno: %s\n", menorNota, alunoMenorNota);
        System.out.printf("Maior média: %.2f - Aluno: %s\n", maiorMedia, alunoMaiorMedia);
        System.out.printf("Menor média: %.2f - Aluno: %s\n", menorMedia, alunoMenorMedia);
        System.out.printf("Média geral da turma: %.2f\n", mediaGeral);

        System.out.println("\nAlunos acima da média geral:");
        for (int i = 0; i < N; i++) {
            if (medias[i] > mediaGeral) {
                System.out.println(nomes[i]);
            }
        }

        System.out.println("\nAlunos abaixo da média geral:");
        for (int i = 0; i < N; i++) {
            if (medias[i] < mediaGeral) {
                System.out.println(nomes[i]);
            }
        }
        System.out.print("\nDeseja gravar os dados em arquivo? (s/n): ");
        String resposta = input.nextLine().trim().toLowerCase();

        if (resposta.equals("s")) {
            String nomeArquivo = "dados_alunos.txt";
            try (PrintWriter writer = new PrintWriter(new FileWriter(nomeArquivo))) {
                writer.println("Nome e notas de cada aluno:");
                for (int i = 0; i < N; i++) {
                    writer.printf("%s - Nota 1: %.2f, Nota 2: %.2f\n", nomes[i], notas[i][0], notas[i][1]);
                }

                writer.println("\nMédia de cada aluno:");
                for (int i = 0; i < N; i++) {
                    writer.printf("%s - Média: %.2f\n", nomes[i], medias[i]);
                }

                writer.printf("\nMaior nota: %.2f - Aluno: %s\n", maiorNota, alunoMaiorNota);
                writer.printf("Menor nota: %.2f - Aluno: %s\n", menorNota, alunoMenorNota);
                writer.printf("Maior média: %.2f - Aluno: %s\n", maiorMedia, alunoMaiorMedia);
                writer.printf("Menor média: %.2f - Aluno: %s\n", menorMedia, alunoMenorMedia);
                writer.printf("Média geral da turma: %.2f\n", mediaGeral);

                writer.println("\nAlunos acima da média geral:");
                for (int i = 0; i < N; i++) {
                    if (medias[i] > mediaGeral) {
                        writer.println(nomes[i]);
                    }
                }

                writer.println("\nAlunos abaixo da média geral:");
                for (int i = 0; i < N; i++) {
                    if (medias[i] < mediaGeral) {
                        writer.println(nomes[i]);
                    }
                }
                System.out.println("Dados gravados no arquivo " + nomeArquivo);
            } catch (IOException e) {
                System.out.println("Erro ao gravar arquivo: " + e.getMessage());
            }
        } else {
            System.out.println("Dados não gravados.");
        }
        input.close();
    }
}
