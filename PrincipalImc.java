import java.util.Locale;
import java.util.Scanner;

class Pessoa {
    // Atributos encapsulados
    private String nome;
    private String sobrenome;
    private int idade;
    private double altura;
    private double peso;
    private double imc;

    // Construtor
    public Pessoa(String nome, String sobrenome, int idade, double altura, double peso) {
        this.nome = nome;
        this.sobrenome = sobrenome;
        this.idade = idade;
        this.altura = altura;
        this.peso = peso;
    }

    // Método para calcular o IMC
    public void calculaIMC() {
        // Fórmula: peso / (altura * altura)
        this.imc = this.peso / (this.altura * this.altura);
    }

    // Método para informar a faixa de obesidade
    public String informaObesidade() {
        if (this.imc < 18.5) {
            return "Abaixo do peso";
        } else if (this.imc >= 18.5 && this.imc < 24.9) {
            return "Peso normal";
        } else if (this.imc >= 25 && this.imc < 29.9) {
            return "Sobrepeso";
        } else if (this.imc >= 30 && this.imc < 34.9) {
            return "Obesidade Grau I";
        } else if (this.imc >= 35 && this.imc < 39.9) {
            return "Obesidade Grau II";
        } else {
            return "Obesidade Grau III (Mórbida)";
        }
    }

    // Getters e Setters
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getSobrenome() { return sobrenome; }
    public void setSobrenome(String sobrenome) { this.sobrenome = sobrenome; }

    public int getIdade() { return idade; }
    public void setIdade(int idade) { this.idade = idade; }

    public double getAltura() { return altura; }
    public void setAltura(double altura) { this.altura = altura; }

    public double getPeso() { return peso; }
    public void setPeso(double peso) { this.peso = peso; }

    public double getImc() { return imc; }
}

public class PrincipalImc {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.println("--- Calculadora de IMC ---");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("Sobrenome: ");
        String sobrenome = scanner.nextLine();

        System.out.print("Idade: ");
        int idade = scanner.nextInt();

        System.out.print("Altura (em metros, ex: 1.75): ");
        double altura = scanner.nextDouble();

        System.out.print("Peso (em kg, ex: 70.5): ");
        double peso = scanner.nextDouble();

        // Instanciando o objeto
        Pessoa pessoa = new Pessoa(nome, sobrenome, idade, altura, peso);

        // Calculando e exibindo
        pessoa.calculaIMC();

        System.out.printf("\n%s %s, seu IMC é: %.2f\n", pessoa.getNome(), pessoa.getSobrenome(), pessoa.getImc());
        System.out.println("Classificação: " + pessoa.informaObesidade());

        scanner.close();
    }
}