import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        mostrarMensagem();

        System.out.println();

        Scanner scanner = new Scanner(System.in);

        int opcao = 0;

        Reserva[] reservas = new Reserva[10];
        int quantidadeReservas = 0;

        System.out.println("˜˜˜˜˜SISTEMA DE RESERVA˜˜˜˜˜");
        System.out.println();

       do {

           System.out.println("1 - Nova Reserva");
           System.out.println("2 - Listar Reservas");
           System.out.println("3 - Buscar Reserva por nome");
           System.out.println("4 - Ordenar reservas por números de dias");
           System.out.println("5 - Sair");

           System.out.println();

           System.out.println("Escolha uma opcao:");

           opcao = scanner.nextInt();

           switch (opcao) {
               case 1:
                   quantidadeReservas = cadastrarReserva (scanner, reservas, quantidadeReservas);
                   break;

               case 2:
                   for (int i = 0; i < quantidadeReservas; i++){
                       System.out.println(reservas[i]);
                   }
                   break;

               case 3:
                   scanner.nextLine();

                   System.out.println("Digite o nome do hóspede:");
                   String nomeBusca = scanner.nextLine();

                   boolean encontrou = false;

                   for (int i = 0; i < quantidadeReservas; i++) {

                       if (reservas[i].getNomeHospede().toLowerCase().contains(nomeBusca.toLowerCase())) {
                           System.out.println(reservas[i]);
                           encontrou = true;
                       }
                   }

                   if (!encontrou) {
                       System.out.println("Nenhuma reserva encontrada!");
                   }

                   break;

               case 4:
                   for (int i = 0; i < quantidadeReservas; i++){
                       for(int j = i + 1; j < quantidadeReservas; j++){
                           if(reservas[i].getNumeroDias() < reservas[j].getNumeroDias()) {
                               Reserva temporaria = reservas[i];
                               reservas[i] = reservas[j];
                               reservas[j] = temporaria;
                           }
                       }
                   }
                   System.out.println("Reservas ordenadas por número de dias:");
                   for (int i = 0; i < quantidadeReservas; i++) {
                       System.out.println(reservas[i]);
                   }
                   break;

               case 5:
                   System.out.println("Encerrando o sistema...");
                   break;

               default:
                   System.out.println("Opção inválida!");
                   break;
           }

       } while (opcao != 5);

    }

    public static void mostrarMensagem(){
        System.out.println("Sistema de reservas");
    }

    public static int cadastrarReserva(Scanner scanner, Reserva[] reservas, int quantidadeReservas ) {

        if (quantidadeReservas > reservas.length) {
            System.out.println("Limite de reservas atingido!");
            return quantidadeReservas;
        }

        scanner.nextLine();
        System.out.println();

        System.out.println("Digite o nome do hóspede: ");
        String nome = scanner.nextLine();

        System.out.println("Digite o tipo do quarto: ");
        String quarto = scanner.nextLine();

        System.out.println("Digite os dias: ");
        int numeroDias = scanner.nextInt();

        System.out.println("Digite o valor da diária: ");
        double valorDiaria = scanner.nextDouble();

        System.out.println("Hóspede cadastrado com sucesso!");

        System.out.println();

        Reserva reserva = new Reserva(
                nome,
                quarto,
                numeroDias,
                valorDiaria
        );

        reservas[quantidadeReservas] = reserva;
        quantidadeReservas++;

        return quantidadeReservas;

    }

}