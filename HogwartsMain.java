import java.util.Locale;
import java.util.Scanner;

class Aluno {
    // Atributos
    private String nome;
    private int idade;
    private double coragem;
    private double inteligencia;
    private double ambicao;
    private double lealdade;
    // Adicionados para satisfazer a fórmula pedida
    private double estrategia;
    private double criatividade;
    private String casa;

    // Construtor
    public Aluno(String nome, int idade, double coragem, double inteligencia, double ambicao,
                 double lealdade, double estrategia, double criatividade) {
        this.nome = nome;
        this.idade = idade;
        this.coragem = coragem;
        this.inteligencia = inteligencia;
        this.ambicao = ambicao;
        this.lealdade = lealdade;
        this.estrategia = estrategia;
        this.criatividade = criatividade;
    }

    // Método para calcular e definir a casa
    public void calcularCasa() {
        double pGrifinoria = (2 * coragem) + lealdade;
        double pSonserina = (2 * ambicao) + estrategia;
        double pCorvinal = (2 * inteligencia) + criatividade;
        double pLufaLufa = ((2 * lealdade) + coragem) / 3.0;

        // Lógica para encontrar a maior pontuação
        double maiorPontuacao = pGrifinoria;
        this.casa = "Grifinória";

        if (pSonserina > maiorPontuacao) {
            maiorPontuacao = pSonserina;
            this.casa = "Sonserina";
        }
        if (pCorvinal > maiorPontuacao) {
            maiorPontuacao = pCorvinal;
            this.casa = "Corvinal";
        }
        if (pLufaLufa > maiorPontuacao) {
            this.casa = "Lufa-Lufa";
        }
    }

    // Método para exibir informações
    public void exibirInformacoes() {
        System.out.println("\n=== Resultado da Seleção ===");
        System.out.println("Aluno: " + this.nome + " | Idade: " + this.idade);
        System.out.println("A casa escolhida pelo Chapéu Seletor é: O GRANDE CLÃ DA " + this.casa.toUpperCase() + "!");
        System.out.println("============================\n");
    }
}

public class HogwartsMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);
        String continuar = "s";

        System.out.println("Cerimônia de Seleção de Hogwarts Iniciada!");

        while (continuar.equalsIgnoreCase("s")) {
            System.out.print("\nNome do aluno: ");
            String nome = scanner.next();
            scanner.nextLine(); // limpar buffer

            System.out.print("Idade: ");
            int idade = scanner.nextInt();

            System.out.println("Avalie os traços do aluno (de 0 a 10):");
            System.out.print("Coragem: ");
            double coragem = scanner.nextDouble();

            System.out.print("Inteligência: ");
            double inteligencia = scanner.nextDouble();

            System.out.print("Ambição: ");
            double ambicao = scanner.nextDouble();

            System.out.print("Lealdade: ");
            double lealdade = scanner.nextDouble();

            System.out.print("Estratégia: ");
            double estrategia = scanner.nextDouble();

            System.out.print("Criatividade: ");
            double criatividade = scanner.nextDouble();

            Aluno aluno = new Aluno(nome, idade, coragem, inteligencia, ambicao, lealdade, estrategia, criatividade);

            aluno.calcularCasa();
            aluno.exibirInformacoes();

            System.out.print("Deseja avaliar outro aluno? (s/n): ");
            continuar = scanner.next();
        }

        System.out.println("Cerimônia encerrada. Bem-vindos a Hogwarts!");
        scanner.close();
    }
}