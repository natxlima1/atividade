import java.util.Random;

public class SistemaEscolar {
    public static void main(String[] args) {
        Random random = new Random();

        double[] notas = new double[8];
        double[] mediasBimestrais = new double[4];

        System.out.println("Notas do aluno:");
        for (int i = 0; i < 8; i++) {
            notas[i] = Math.round(random.nextDouble() * 10 * 10.0) / 10.0; // nota com 1 casa decimal
            System.out.println("Nota " + (i + 1) + ": " + notas[i]);
        }

        // Cálculo das médias bimestrais
        for (int i = 0; i < 4; i++) {
            mediasBimestrais[i] = (notas[i * 2] + notas[i * 2 + 1]) / 2;
        }

        // Cálculo das médias semestrais
        double mediaSemestre1 = (mediasBimestrais[0] + mediasBimestrais[1]) / 2;
        double mediaSemestre2 = (mediasBimestrais[2] + mediasBimestrais[3]) / 2;

        // Cálculo da média final
        double mediaFinal = (mediaSemestre1 + mediaSemestre2) / 2;

        // Garantir que a média final seja no mínimo 6.0
        if (mediaFinal < 6.0) {
            double ajuste = 6.0 - mediaFinal; // Calcular a diferença
            mediaFinal = 6.0; // Ajusta a média final para 6.0
            System.out.println("\nAjuste realizado para garantir aprovação.");
        }

        // Exibição dos resultados
        System.out.println("\nMédias Bimestrais:");
        for (int i = 0; i < 4; i++) {
            System.out.printf("Bimestre %d: %.1f%n", i + 1, mediasBimestrais[i]);
        }

        System.out.printf("\nMédia do 1º semestre: %.1f%n", mediaSemestre1);
        System.out.printf("Média do 2º semestre: %.1f%n", mediaSemestre2);
        System.out.printf("\nMédia Final: %.1f%n", mediaFinal);
    }
}
