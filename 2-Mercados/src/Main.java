import java.util.Scanner;
import java.io.*;

public class Main {
    public static void main(String[] args) {
        final int PRODUTOS = 5;
        final int SUPERMERCADOS = 5;

        double[][] precos = new double[PRODUTOS][SUPERMERCADOS];
        double[] somaPorSupermercado = new double[SUPERMERCADOS];
        double[] mediaPorProduto = new double[PRODUTOS];

        Scanner input = new Scanner(System.in);

        for (int p = 0; p < PRODUTOS; p++) {
            for (int s = 0; s < SUPERMERCADOS; s++) {
                System.out.print("Preço do produto " + (p + 1) + " no supermercado " + (s + 1) + ": ");
                precos[p][s] = input.nextDouble();
            }
        }

        for (int s = 0; s < SUPERMERCADOS; s++) {
            double soma = 0;
            for (int p = 0; p < PRODUTOS; p++) {
                soma += precos[p][s];
            }
            somaPorSupermercado[s] = soma;
        }

        for (int p = 0; p < PRODUTOS; p++) {
            double soma = 0;
            for (int s = 0; s < SUPERMERCADOS; s++) {
                soma += precos[p][s];
            }
            mediaPorProduto[p] = soma / SUPERMERCADOS;
        }

        double menorValor = somaPorSupermercado[0];
        double maiorValor = somaPorSupermercado[0];
        int indiceMenor = 0;
        int indiceMaior = 0;

        for (int s = 1; s < SUPERMERCADOS; s++) {
            if (somaPorSupermercado[s] < menorValor) {
                menorValor = somaPorSupermercado[s];
                indiceMenor = s;
            }
            if (somaPorSupermercado[s] > maiorValor) {
                maiorValor = somaPorSupermercado[s];
                indiceMaior = s;
            }
        }

        System.out.println("\nPreços em cada supermercado:");
        for (int s = 0; s < SUPERMERCADOS; s++) {
            System.out.print("Supermercado " + (s + 1) + ": ");
            for (int p = 0; p < PRODUTOS; p++) {
                System.out.print(precos[p][s] + " ");
            }
            System.out.println();
        }

        System.out.println("\nMédia de preço por produto:");
        for (int p = 0; p < PRODUTOS; p++) {
            System.out.printf("Produto %d: %.2f\n", p + 1, mediaPorProduto[p]);
        }

        System.out.println("\nSoma de preços por supermercado:");
        for (int s = 0; s < SUPERMERCADOS; s++) {
            System.out.printf("Supermercado %d: %.2f\n", s + 1, somaPorSupermercado[s]);
        }

        System.out.printf("\nSupermercado mais barato: Supermercado %d - Total: %.2f\n", indiceMenor + 1, menorValor);
        System.out.printf("Supermercado mais caro: Supermercado %d - Total: %.2f\n", indiceMaior + 1, maiorValor);

        String nomeArquivo = "precos.txt";
        try (PrintWriter writer = new PrintWriter(new FileWriter(nomeArquivo))) {
            writer.println("Preços em cada supermercado:");
            for (int s = 0; s < SUPERMERCADOS; s++) {
                writer.print("Supermercado " + (s + 1) + ": ");
                for (int p = 0; p < PRODUTOS; p++) {
                    writer.printf("%.2f ", precos[p][s]);
                }
                writer.println();
            }
            writer.println("\nMédia de preço por produto:");
            for (int p = 0; p < PRODUTOS; p++) {
                writer.printf("Produto %d: %.2f\n", p + 1, mediaPorProduto[p]);
            }
            writer.println("\nSoma de preços por supermercado:");
            for (int s = 0; s < SUPERMERCADOS; s++) {
                writer.printf("Supermercado %d: %.2f\n", s + 1, somaPorSupermercado[s]);
            }
            writer.printf("\nSupermercado mais barato: Supermercado %d - Total: %.2f\n", indiceMenor + 1, menorValor);
            writer.printf("Supermercado mais caro: Supermercado %d - Total: %.2f\n", indiceMaior + 1, maiorValor);
        } catch (Exception e) {
            System.out.println("Erro ao gravar arquivo: " + e.getMessage());
        }

        System.out.println("\nConteúdo do arquivo:");
        try (BufferedReader reader = new BufferedReader(new FileReader(nomeArquivo))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                System.out.println(linha);
            }
        } catch (Exception e) {
            System.out.println("Erro ao ler arquivo: " + e.getMessage());
        }

        input.close();
    }
}
