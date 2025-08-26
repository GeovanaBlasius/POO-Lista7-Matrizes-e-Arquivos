import java.util.Scanner;
import java.io.*;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Quantos atletas? ");
        int N = input.nextInt();

        double[][] saltos = new double[N][5];
        double[] medias = new double[N];

        for (int i = 0; i < N; i++) {
            System.out.println("Atleta " + (i + 1));

            double soma = 0;
            double pior = 1000000;

            for (int j = 0; j < 5; j++) {
                System.out.print("Digite o salto " + (j + 1) + ": ");
                saltos[i][j] = input.nextDouble();

                soma += saltos[i][j];

                if (saltos[i][j] < pior) {
                    pior = saltos[i][j];
                }
            }
            medias[i] = (soma - pior) / 4;
            System.out.println("Média do atleta " + (i + 1) + ": " + medias[i]);
        }

        int indiceMaior = 0;
        int indiceMenor = 0;
        for (int i = 1; i < N; i++) {
            if (medias[i] > medias[indiceMaior]) {
                indiceMaior = i;
            }
            if (medias[i] < medias[indiceMenor]) {
                indiceMenor = i;
            }
        }

        System.out.println("\nSaltos e médias dos atletas:");
        for (int i = 0; i < N; i++) {
            System.out.print("Atleta " + (i + 1) + ": ");
            for (int j = 0; j < 5; j++) {
                System.out.print(saltos[i][j] + " ");
            }
            System.out.println("- Média: " + medias[i]);
        }
        System.out.println("\nAtleta com maior média: Atleta " + (indiceMaior + 1) + " - " + medias[indiceMaior]);
        System.out.println("Atleta com menor média: Atleta " + (indiceMenor + 1) + " - " + medias[indiceMenor]);

        input.nextLine();
        System.out.print("\nDeseja salvar os dados no arquivo? (s/n): ");
        String resposta = input.nextLine();

        if (resposta.equalsIgnoreCase("s")) {
            try {
                PrintWriter writer = new PrintWriter("dados_olimpiadas.txt");

                for (int i = 0; i < N; i++) {
                    writer.print("Atleta " + (i + 1) + ": ");
                    for (int j = 0; j < 5; j++) {
                        writer.print(saltos[i][j] + " ");
                    }
                    writer.println("- Média: " + medias[i]);
                }

                writer.println("Atleta com maior média: Atleta " + (indiceMaior + 1) + " - " + medias[indiceMaior]);
                writer.println("Atleta com menor média: Atleta " + (indiceMenor + 1) + " - " + medias[indiceMenor]);

                writer.close();
                System.out.println("Dados salvos no arquivo dados_olimpiadas.txt");
            } catch (Exception e) {
                System.out.println("Erro ao salvar arquivo.");
            }
        } else {
            System.out.println("Dados não foram salvos.");
        }

        input.close();
    }
}
