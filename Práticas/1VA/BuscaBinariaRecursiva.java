public class BuscaBinariaRecursiva {

  
    public static int buscaBinaria(int[] vetor, int esquerda, int direita, int chave) {
        if (esquerda > direita) {
            return -1; 
        }

        int meio = (esquerda + direita) / 2;

        if (vetor[meio] == chave) {
            return meio; 
        } 
        else if (chave < vetor[meio]) {
           
            return buscaBinaria(vetor, esquerda, meio - 1, chave);
        } 
        else {
           
            return buscaBinaria(vetor, meio + 1, direita, chave);
        }
    }

    public static void main(String[] args) {
        int[] numeros = {2, 4, 6, 8, 10, 12, 14, 16, 18};
        int chave = 10;

        int posicao = buscaBinaria(numeros, 0, numeros.length - 1, chave);

        if (posicao != -1) {
            System.out.println("Elemento " + chave + " encontrado na posição " + posicao);
        } else {
            System.out.println("Elemento " + chave + " não encontrado no vetor.");
        }
    }
}
