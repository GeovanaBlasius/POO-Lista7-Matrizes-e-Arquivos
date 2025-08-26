import java.util.Scanner;
import java.util.Random;
import java.util.Arrays;
import java.io.*;

public class Main {
    public static final int NUMEROS_POR_CARTELA = 6;
    public static final int MAX_NUMERO = 60;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Quantas cartelas deseja preencher? ");
        int N = input.nextInt();
        input.nextLine();

        int[][] cartelas = new int[N][NUMEROS_POR_CARTELA];
        int[] resultados = new int[NUMEROS_POR_CARTELA];

        for (int i = 0; i < NUMEROS_POR_CARTELA; i++) {
            int num;
            do {
                num = random.nextInt(MAX_NUMERO) + 1;
            } while (contains(resultados, num, i));
            resultados[i] = num;
        }
        Arrays.sort(resultados);

        for (int i = 0; i < N; i++) {
            int count = 0;
            while (count < NUMEROS_POR_CARTELA) {
                int num = random.nextInt(MAX_NUMERO) + 1;
                if (!contains(cartelas[i], num, count)) {
                    cartelas[i][count] = num;
                    count++;
                }
            }
            Arrays.sort(cartelas[i]);
        }

        System.out.println("\nResultado da Loteria:");
        for (int num : resultados) {
            System.out.print(num + " ");
        }
        System.out.println("\n");

        int[] acertos = new int[N];
        for (int i = 0; i < N; i++) {
            int acertou = 0;
            for (int num : cartelas[i]) {
                if (contains(resultados, num, resultados.length)) {
                    acertou++;
                }
            }
            acertos[i] = acertou;
            System.out.print("Cartela " + (i + 1) + ": ");
            for (int num : cartelas[i]) {
                System.out.print(num + " ");
            }
            System.out.println(" - Acertos: " + acertou);
        }
        System.out.print("\nDeseja salvar os dados em arquivo? (s/n): ");
        String resposta = input.nextLine().trim().toLowerCase();

        if (resposta.equals("s")) {
            String nomeArquivo = "loteria_dados.txt";
            try (PrintWriter writer = new PrintWriter(new FileWriter(nomeArquivo))) {
                writer.print("Resultado da Loteria: ");
                for (int num : resultados) {
                    writer.print(num + " ");
                }
                writer.println("\n");

                for (int i = 0; i < N; i++) {
                    writer.print("Cartela " + (i + 1) + ": ");
                    for (int num : cartelas[i]) {
                        writer.print(num + " ");
                    }
                    writer.println("- Acertos: " + acertos[i]);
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
    public static boolean contains(int[] array, int value, int length) {
        for (int i = 0; i < length; i++) {
            if (array[i] == value) {
                return true;
            }
        }
        return false;
    }
}
