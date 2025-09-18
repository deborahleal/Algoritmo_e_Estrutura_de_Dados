import java.util.Scanner;
import java.util.Arrays;

public class BuscaBinariaRecursivaInterativa {

    // Método recursivo da busca binária
    public static int buscaBinaria(int[] vetor, int esquerda, int direita, int chave) {
        if (esquerda > direita) {
            return -1; // elemento não encontrado
        }

        int meio = (esquerda + direita) / 2;

        if (vetor[meio] == chave) {
            return meio; // elemento encontrado
        } else if (chave < vetor[meio]) {
            return buscaBinaria(vetor, esquerda, meio - 1, chave); // busca na esquerda
        } else {
            return buscaBinaria(vetor, meio + 1, direita, chave); // busca na direita
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Lendo o tamanho do vetor
        System.out.print("Digite o tamanho do vetor: ");
        int n = sc.nextInt();
        int[] vetor = new int[n];

        // Lendo os elementos do vetor
        System.out.println("Digite os elementos do vetor:");
        for (int i = 0; i < n; i++) {
            vetor[i] = sc.nextInt();
        }

        // Garantindo que o vetor esteja ordenado
        Arrays.sort(vetor);
        System.out.println("Vetor ordenado: " + Arrays.toString(vetor));

        // Lendo o valor a ser buscado
        System.out.print("Digite o número que deseja buscar: ");
        int chave = sc.nextInt();

        // Executando a busca binária
        int posicao = buscaBinaria(vetor, 0, vetor.length - 1, chave);

        // Exibindo o resultado
        if (posicao != -1) {
            System.out.println("Elemento " + chave + " encontrado na posição " + posicao);
        } else {
            System.out.println("Elemento " + chave + " não encontrado no vetor.");
        }

        sc.close();
    }
}

