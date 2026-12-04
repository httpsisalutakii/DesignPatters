import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Escolha o canal de notificação:");
        System.out.println("1 - Email");
        System.out.println("2 - SMS");
        System.out.println("3 - Push");

        int opcao = scanner.nextInt();
        scanner.nextLine();

        ServicoNotificacao servico;

        switch (opcao) {

            case 1:
                servico = new ServicoEmail();
                break;

            case 2:
                servico = new ServicoSMS();
                break;

            case 3:
                servico = new ServicoPush();
                break;

            default:
                System.out.println("Opção inválida!");
                scanner.close();
                return;
        }

        System.out.print("Digite a mensagem: ");
        String mensagem = scanner.nextLine();

        servico.notificar(mensagem);

        scanner.close();
    }
}