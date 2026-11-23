package AtividadesGpt.ReforcandoTodaLogica.ArraysUnidimensionais;

public class AnalisadorNotas {
    public static void main(String[] args) {
        double[] notas = {7.5, 4.0, 9.2, 5.5, 10.0, 6.8};

        double soma = 0;
        double maior = notas[0];
        double menor = notas[0];

        for (int i = 0; i < notas.length; i++) {
            soma += notas[i];

            if (notas[i] > maior) {
                maior = notas[i];
            }

            if (notas[i] < menor) {
                menor = notas[i];
            }
        }
        double media = soma / notas.length;

        System.out.println("\n======== RELATÓRIO ========");
        System.out.println("Soma total = " + soma);
        System.out.println("Média dos alunos = " + media);
        System.out.println("Maior nota = " + maior);
        System.out.println("Menor nota = " + menor);
    }
}
