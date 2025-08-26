import java.util.Scanner;
import java.io.*;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        final int MIN = 3;
        final int MAX = 11;
        int tamanho = 0;

        while (true) {
            System.out.print("Digite um número inteiro ímpar entre 3 e 11: ");
            if (input.hasNextInt()) {
                tamanho = input.nextInt();
                if (tamanho >= MIN && tamanho <= MAX && tamanho % 2 != 0) {
                    break;
                } else {
                    System.out.println("O número deve ser ímpar e entre 3 e 11.");
                }
            } else {
                System.out.println("Entrada inválida. Digite um número inteiro.");
                input.next();
            }
        }

        int[][] matriz = new int[tamanho][tamanho];
        int soma = 0;
        int maior = Integer.MIN_VALUE;
        int menor = Integer.MAX_VALUE;
        int pares = 0;
        int impares = 0;
        int somaDiagonalPrincipal = 0;
        int somaDiagonalSecundaria = 0;

        System.out.println("\nDigite os valores da matriz:");
        for (int i = 0; i < tamanho; i++) {
            for (int j = 0; j < tamanho; j++) {
                System.out.print("Posição [" + i + "][" + j + "]: ");
                matriz[i][j] = input.nextInt();

                int valor = matriz[i][j];
                soma += valor;
                if (valor > maior) maior = valor;
                if (valor < menor) menor = valor;
                if (valor % 2 == 0) pares++;
                else impares++;
                if (i == j) somaDiagonalPrincipal += valor;
                if (i + j == tamanho - 1) somaDiagonalSecundaria += valor;
            }
        }
        double media = (double) soma / (tamanho * tamanho);
        System.out.println("\nMatriz formatada:");
        for (int i = 0; i < tamanho; i++) {
            for (int j = 0; j < tamanho; j++) {
                System.out.printf("%4d", matriz[i][j]);
            }
            System.out.println();
        }

        System.out.printf("\nSoma dos elementos: %d\n", soma);
        System.out.printf("Média dos elementos: %.2f\n", media);
        System.out.println("Maior valor: " + maior);
        System.out.println("Menor valor: " + menor);
        System.out.println("Quantidade de pares: " + pares);
        System.out.println("Quantidade de ímpares: " + impares);
        System.out.println("Soma da diagonal principal: " + somaDiagonalPrincipal);
        System.out.println("Soma da diagonal secundária: " + somaDiagonalSecundaria);

        String nomeArquivo = "resultado_matriz.txt";
        try (PrintWriter writer = new PrintWriter(new FileWriter(nomeArquivo))) {
            writer.println("Matriz:");
            for (int i = 0; i < tamanho; i++) {
                for (int j = 0; j < tamanho; j++) {
                    writer.printf("%4d", matriz[i][j]);
                }
                writer.println();
            }
            writer.println();
            writer.println("Soma dos elementos: " + soma);
            writer.printf("Média dos elementos: %.2f\n", media);
            writer.println("Maior valor: " + maior);
            writer.println("Menor valor: " + menor);
            writer.println("Quantidade de pares: " + pares);
            writer.println("Quantidade de ímpares: " + impares);
            writer.println("Soma da diagonal principal: " + somaDiagonalPrincipal);
            writer.println("Soma da diagonal secundária: " + somaDiagonalSecundaria);
            System.out.println("\nDados gravados em: " + nomeArquivo);
        } catch (IOException e) {
            System.out.println("Erro ao gravar o arquivo: " + e.getMessage());
        }

        System.out.println("\nConteúdo do arquivo:");
        try (BufferedReader reader = new BufferedReader(new FileReader(nomeArquivo))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                System.out.println(linha);
            }
        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo: " + e.getMessage());
        }
        input.close();
    }
}
