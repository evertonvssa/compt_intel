package algorithm;

import java.util.List;
import java.util.ArrayList;
import java.util.Random;

public class Gen {
    private List<List<Integer>> individuos = new ArrayList<>();

    private static int taxaCruza;
    private static int taxaMut;
    private static int tamanhoPop;
    private static int lenGene;

    public Gen() {

    }

    public Gen(int taxaMut, int tamanhoPop, int lenGene, int taxaCruza) {
        if (taxaMut < 0) {
            this.taxaMut = 0;
        } else if (taxaMut > 100) {
            this.taxaMut = 100;
        } else {
            this.taxaMut = taxaMut;
        }

        if (taxaCruza < 0) {
            this.taxaCruza = 0;
        } else if (taxaCruza > 100) {
            this.taxaCruza = 100;
        } else {
            this.taxaCruza = taxaCruza;
        }

        if (lenGene < 0) {
            this.lenGene = 1;
        } else {
            this.lenGene = lenGene;
        }

        if (tamanhoPop < 0) {
            this.tamanhoPop = 1;
        } else {
            this.tamanhoPop = tamanhoPop;
        }
    }

    public int getMutacao() {
        return this.taxaMut;
    }

    public void setMutacao(int taxaMut) {
        if (taxaMut < 0) {
            this.taxaMut = 0;
        } else if (taxaMut > 100) {
            this.taxaMut = 100;
        } else {
            this.taxaMut = taxaMut;
        }
    }

    public int getCruza() {
        return this.taxaCruza;
    }

    public void setCruza(int taxaCruza) {
        if (taxaCruza < 0) {
            this.taxaCruza = 0;
        } else if (taxaCruza > 100) {
            this.taxaCruza = 100;
        } else {
            this.taxaCruza = taxaCruza;
        }
    }

    public int getLenGene() {
        return this.lenGene;
    }

    public void setLenGene(int lenGene) {
        if (lenGene < 0) {
            this.lenGene = 1;
        } else {
            this.lenGene = lenGene;
        }
    }

    public int getTamPop() {
        return this.tamanhoPop;
    }

    public void setTamPop(int tamanhoPop) {
        if (tamanhoPop < 0) {
            this.tamanhoPop = 1;
        } else {
            this.tamanhoPop = tamanhoPop;
        }
    }

    public List<List<Integer>> getLista() {
        return this.individuos;
    }

    public void addLista(List<Integer> lista) {
        if (lista.size() < this.lenGene) {
            int diferenca = this.lenGene - lista.size();

            for (int i = 0; i < diferenca; i++) {
                lista.add(0);
            }
        } else if (lista.size() > this.lenGene) {
            for (int j = lista.size() - 1; j >= this.lenGene; j--) {
                lista.remove(j);
            }
        }

        this.individuos.add(lista);
    }

    public void mutar(List<Integer> lista, Random rand) {
        for (int i = 0; i < lista.size(); i++) {
            int mutacao = rand.nextInt(this.lenGene) + 1;

            if (mutacao <= this.taxaMut) {
                lista.set(i, rand.nextInt(10));
            }
        }
    }

    public void mutarLista(Random rand) {
        for (List<Integer> lista : this.individuos) {
            mutar(lista, rand);
        }
    }

    public List<Integer> gerarIndividuo(Random rand) {
        List<Integer> lista = new ArrayList<>();

        for (int i = 0; i < lenGene; i++) {
            lista.add(rand.nextInt(10));
        }

        return lista;
    }

    public List<List<Integer>> gerarPopulacao(Random rand) {
        List<List<Integer>> lista = new ArrayList<>();

        for (int i = 0; i < this.tamanhoPop; i++) {
            lista.add(gerarIndividuo(rand));
        }

        return lista;
    }

    public List<List<Integer>> crossOver(List<Integer> individuoA, List<Integer> individuoB, Random rand) {
        List<List<Integer>> lista = new ArrayList<>();

        List<Integer> filhoA = new ArrayList<>();
        List<Integer> filhoB = new ArrayList<>();

        int pontoCorte = rand.nextInt(lenGene - 1) + 1;

        for (int j = 0; j < pontoCorte; j++) {
            filhoA.add(individuoA.get(j));
            filhoB.add(individuoB.get(j));
        }

        for (int j = pontoCorte; j < lenGene; j++) {
            filhoA.add(individuoB.get(j));
            filhoB.add(individuoA.get(j));
        }

        lista.add(filhoA);
        lista.add(filhoB);

        return lista;
    }

    public void cruzamento(Random rand) {
        for (int i = 0; i < individuos.size() - 1; i += 2) {
            int cruzar = rand.nextInt(100);

            if (cruzar < this.taxaCruza) {
                List<List<Integer>> lista = crossOver(this.individuos.get(i), this.individuos.get(i + 1), rand);

                this.individuos.set(i, lista.get(0));
                this.individuos.set(i + 1, lista.get(1));
            }
        }
    }

    public void addMembros(Random rand) {
        for (int i = 0; i < tamanhoPop; i++) {
            int novoInd = rand.nextInt(100);

            if (novoInd < this.taxaMut) {
                this.individuos.set(i, gerarIndividuo(rand));
            }
        }
    }

    public int calcularFitness(List<Integer> individuo) {
        int fitness = 0;
        for (int gene : individuo) {
            fitness += gene;
        }
        return fitness;
    }

    public void selecaoTorneio(Random rand) {
        List<List<Integer>> novaPopulacao = new ArrayList<>();
        int tamanhoTorneio = 3;

        for (int i = 0; i < this.tamanhoPop; i++) {
            List<Integer> melhor = null;
            int melhorFitness = -1;

            for (int j = 0; j < tamanhoTorneio; j++) {
                List<Integer> sorteado = this.individuos.get(rand.nextInt(this.tamanhoPop));
                int fitnessSorteado = calcularFitness(sorteado);

                if (melhor == null || fitnessSorteado > melhorFitness) {
                    melhor = sorteado;
                    melhorFitness = fitnessSorteado;
                }
            }

            novaPopulacao.add(new ArrayList<>(melhor));
        }

        this.individuos = novaPopulacao;
    }
}
