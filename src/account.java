import java.util.Scanner;

public class account {
    public static void main(String[] args) {
        String name = "Guts";
        String accountType = "Corrente";
        double balance = 1699.99;
        int options = 0;

        System.out.println("***************************");
        System.out.println("\nNome do cliente: " + name);
        System.out.println("Tipo conta: " + accountType);
        System.out.println("Saldo atual: " + balance);
        System.out.println("\n***************************");

        String menu = """
                
                ** Digite sua opção **
                
                1 - Consultar saldo
                2 - Transferir valor
                3 - Receber valor 
                4 - Sair
                """;
        Scanner reading = new Scanner(System.in);

        while (options != 4) {
            System.out.println(menu);
            options = reading.nextInt();

            if (options == 1) {
                System.out.println("Olá " + name + ", seu saldo é " + balance);
            } else if (options == 2) {
                System.out.println("** Digite o valor da transferência **");
                double transfer = reading.nextInt();
                if (transfer > balance) {
                    System.out.println("A transferência falhou, não há saldo");
                } else {
                    balance -= transfer;
                    System.out.println("Transferência enviada com êxito, seu novo saldo é " + balance);
                }
            } else if (options == 3) {
                System.out.println("** Digite o valor a ser recebido **");
                double receive = reading.nextInt();
                balance += receive;
                System.out.println("valor recebido, o novo saldo é " + balance);
            } else if (options != 4) {
                System.out.println("Opção inválida!");
            }
        }
    }
}