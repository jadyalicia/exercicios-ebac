import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Quantidade de alunos: ");
        int quantidadeAlunos = scanner.nextInt();

        System.out.print("Quantidade de provas no ano: ");
        int quantidadeProvas = scanner.nextInt();
        scanner.nextLine();

        Aluno[] alunos = new Aluno[quantidadeAlunos];

        for (int i = 0; i < quantidadeAlunos; i++) {

            System.out.println("\nCadastro do Aluno " + (i + 1));

            System.out.print("Nome: ");
            String nome = scanner.nextLine();

            System.out.print("Idade: ");
            int idade = scanner.nextInt();

            Aluno aluno = new Aluno(nome, idade, quantidadeProvas);

            for (int j = 0; j < quantidadeProvas; j++) {

                double nota;

                do {
                    System.out.print("Digite a nota da prova " + (j + 1) + ": ");
                    nota = scanner.nextDouble();

                    if (nota < 0 || nota > 10) {
                        System.out.println("Nota inválida! Digite uma nota entre 0 e 10.");
                    }

                } while (nota < 0 || nota > 10);

                aluno.setNota(j, nota);
            }

            alunos[i] = aluno;

            scanner.nextLine();
        }

        System.out.println("\n======= RESULTADO FINAL =======");

        for (Aluno aluno : alunos) {
            aluno.exibirDados();
        }

        scanner.close();
    }
}