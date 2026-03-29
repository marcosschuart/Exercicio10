//Marcos Schuart Nobre de Lima Palhares
//Matrícula: 1261931350

import java.util.*;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner leia = new Scanner(System.in);

        double saldo = 1000.00;
        int opcao = -1;

        while (opcao != 0) {

        System.out.println("=== CAIXA ELETRÔNICO ===");
        System.out.println("1 - Depositar  2 - Sacar  3 - Consultar saldo  0 - Sair");
        System.out.print("Escolha: ");
        opcao = leia.nextInt();

        switch (opcao) {

        case 1: 
        System.out.print("Valor do depósito: R$ ");
        double deposito = leia.nextDouble();

        if (deposito <= 0) {
            System.out.println("Valor inválido!");
        } else {
            saldo += deposito;
            System.out.printf("Depósito realizado. Novo saldo: R$ %.2f%n", saldo);
        }
        break;

        case 2: // Sacar
            System.out.print("Valor do saque: R$ ");
            double saque = leia.nextDouble();

        if (saque <= 0) {
            System.out.println("Valor inválido!");
        } else if (saque > saldo) {
            System.out.printf("Saldo insuficiente. Saldo disponível: R$ %.2f%n", saldo);
        } else {
            saldo -= saque;
            System.out.printf("Saque realizado. Novo saldo: R$ %.2f%n", saldo);
        }
        break;

        case 3: 
            System.out.printf("Saldo atual: R$ %.2f%n", saldo);
                    break;

        case 0: 
            System.out.println("Obrigado. Até logo!");
        break;

        default:
            System.out.println("Opção inválida!");
        }


    }
}
}
