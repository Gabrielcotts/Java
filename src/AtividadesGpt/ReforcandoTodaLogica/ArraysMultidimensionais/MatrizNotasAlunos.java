package AtividadesGpt.ReforcandoTodaLogica.ArraysMultidimensionais;

public class MatrizNotasAlunos {
    public static void main(String[] args) {
        double[][] notasAlunos = {
                {8.0, 7.0, 9.0},
                {5.0, 6.0, 4.0},
                {10.0, 9.5, 9.0},
        };

        System.out.println("--- MÉDIAS ANUAIS DOS ALUNOS ---");
        for (int i = 0; i < notasAlunos.length; i++) {
            double soma = 0;
            for (int j = 0; j < notasAlunos[i].length; j++) {
                soma += notasAlunos[i][j];
            }
            double media = soma / notasAlunos[i].length;
            System.out.println("Aluno " + (i + 1) + " - Média: " + media);
        }
    }
}