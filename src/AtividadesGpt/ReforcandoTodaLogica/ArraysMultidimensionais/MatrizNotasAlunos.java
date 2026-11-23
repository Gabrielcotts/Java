package AtividadesGpt.ReforcandoTodaLogica.ArraysMultidimensionais;

public class MatrizNotasAlunos {
    public static void main(String[] args) {
        double[][] aluno = {
                {8.0, 7.0, 9.0},

                {5.0, 6.0, 4.0},

                {10.0, 9.5, 9.0}
        };

        aluno[0] = new double[]{8.0, 7.0, 9.0};
        aluno[1] = new double[]{5.0, 6.0, 4.0};
        aluno[2] = new double[]{10.0, 9.5, 9.0};

        for (int i = 0; i < aluno.length; i++) {
            System.out.println
                    (
                    aluno[0] + " " +
                    aluno[1] + " " +
                    aluno[2]
                    );

            for (int j = 0; j < aluno.length; j++) {
                System.out.println(aluno[j]);
            }
        }

        System.out.println("--- MÉDIAS ANUAIS DOS ALUNOS ---");
        System.out.println("Aluno 0 - Média: ");
        System.out.println("Aluno 1 - Média: ");
        System.out.println("Aluno 2 - Média: ");
    }
}
