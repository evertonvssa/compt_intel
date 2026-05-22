import java.util.Random;
import java.util.List;
import algorithm.Gen;

public class Main {
    public static void main(String[] args) {
        Random rand = new Random();

        Gen algGenetico = new Gen(5, 50, 10, 80);

        algGenetico.getLista().addAll(algGenetico.gerarPopulacao(rand));

        System.out.println("====== INICIANDO ALGORITMO GENÉTICO ======");
        System.out.println(
                "Problema Definido: Encontrar um individuo superpoderoso com a maior soma possível em seus genes.");
        System.out.println("Soma máxima possível = 90 (gene de tamanho 10, variando max até o número 9 cada espaço).");
        System.out.println("------------------------------------------");

        int geracoes = 100;

        for (int g = 1; g <= geracoes; g++) {
            algGenetico.selecaoTorneio(rand);

            algGenetico.cruzamento(rand);

            algGenetico.mutarLista(rand);

            int melhorFitness = 0;
            List<Integer> melhorIndividuo = null;
            for (List<Integer> ind : algGenetico.getLista()) {
                int fit = algGenetico.calcularFitness(ind);
                if (melhorIndividuo == null || fit > melhorFitness) {
                    melhorFitness = fit;
                    melhorIndividuo = ind;
                }
            }

            if (g % 10 == 0 || g == 1) {
                System.out.println("Geração " + g + "\t| Aptidão de Combate: " + melhorFitness
                        + "\t| Gene do Líder da Matilha: " + melhorIndividuo);
            }
        }

        System.out.println("====== FIM DA ERA ======");
    }
}
