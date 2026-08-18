public class Aluno {

    private String nome;
    private int idade;
    private double[] notas;

    public Aluno(String nome, int idade, int quantidadeProvas) {
        this.nome = nome;
        this.idade = idade;
        this.notas = new double[quantidadeProvas];
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public double[] getNotas() {
        return notas;
    }

    public void setNota(int indice, double nota) {
        this.notas[indice] = nota;
    }

    public double calcularMedia() {
        double soma = 0;

        for (double nota : notas) {
            soma += nota;
        }

        return soma / notas.length;
    }

    public void exibirDados() {
        System.out.println("----------------------------");
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);

        System.out.print("Notas: ");
        for (double nota : notas) {
            System.out.print(nota + " ");
        }

        System.out.printf("\nMédia: %.2f\n", calcularMedia());
    }
}