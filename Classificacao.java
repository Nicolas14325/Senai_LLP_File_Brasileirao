import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;
public class Classificacao {
    static class Time {
        private String nome;
        private int pontos;
        private int golsFeitos;
        private int golsSofridos;

        public Time(String nome) {
            this.nome = nome;
            this.pontos = 0;
            this.golsFeitos = 0;
            this.golsSofridos = 0;
        }

        public String getNome() {
            return nome;
        }

        public int getPontos() {
            return pontos;
        }

        public int getSaldo() {
            return golsFeitos - golsSofridos;
        }

        public void adicionarGols(int feitos, int sofridos) {
            golsFeitos += feitos;
            golsSofridos += sofridos;
        }

        public void adicionarPontos(int pontos) {
            this.pontos += pontos;
        }
    }

    public static void main(String[] args) {

        Map<String, Time> times = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader("jogos.txt"))) {

            String linha;

            while ((linha = br.readLine()) != null) {

                String[] dados = linha.split(",");

                String timeA = dados[1];
                String timeB = dados[2];
                String resultado = dados[3];

                String[] gols = resultado.split("x");

                int golsA = Integer.parseInt(gols[0]);
                int golsB = Integer.parseInt(gols[1]);

                if (!times.containsKey(timeA)) {
                    times.put(timeA, new Time(timeA));
                }

                if (!times.containsKey(timeB)) {
                    times.put(timeB, new Time(timeB));
                }

                Time tA = times.get(timeA);
                Time tB = times.get(timeB);

                tA.adicionarGols(golsA, golsB);
                tB.adicionarGols(golsB, golsA);

                if (golsA > golsB) {
                    tA.adicionarPontos(3);
                } else if (golsB > golsA) {
                    tB.adicionarPontos(3);
                } else {
                    tA.adicionarPontos(1);
                    tB.adicionarPontos(1);
                }
            }

        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo: " + e.getMessage());
            return;
        }

        List<Time> classificacao = new ArrayList<>(times.values());

        classificacao.sort((t1, t2) -> {
            if (t2.getPontos() != t1.getPontos()) {
                return Integer.compare(t2.getPontos(), t1.getPontos());
            }
            return Integer.compare(t2.getSaldo(), t1.getSaldo());
        });

        System.out.println("+----+----------------------+--------+--------+");
        System.out.println("| #  | Time                 | Pontos | Saldo  |");
        System.out.println("+----+----------------------+--------+--------+");

        int posicao = 1;

        for (Time time : classificacao) {
            System.out.printf(
                    "| %-2d | %-20s | %-6d | %-6d |%n",
                    posicao++,
                    time.getNome(),
                    time.getPontos(),
                    time.getSaldo());
        }

        System.out.println("+----+----------------------+--------+--------+");
    }
}