public class FundamentosJava {
    public static void main(String[] args) {
        // Declaração de variáveis primitivas
        int idade = 24;
        double salario = 1765.82;
        boolean estudante = true;
        char letra = 'L';

        // Estrutura condicional if-else
        if (idade >= 18) {
            System.out.println("A pessoa é maior de idade.");
        } else {
            System.out.println("A pessoa é menor de idade.");
        }

        // Estrutura de repetição for
        for (int i = 1; i <= 3; i++) {
            System.out.println("Executando repetição de número: " + i);
        }

        // Tratamento de exceção
        try {
            int [] valores = {10, 20, 30}; // Tentando acessar posição inexistente
            System.out.println(valores[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Erro: posição do array inválida.");
        }
        // Vetor de inteiros
        int[] numeros = {8, 16, 24, 32};
        for (int n : numeros) {
            System.out.println("Valor do vetor: " + n);
        }
        // Matriz 2x4
        int[][] matriz = {
                {1, 2, 3, 4},
                {5, 6, 7, 8}
        };
        // Imprimindo matriz
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }
}