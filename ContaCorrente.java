import java.util.Scanner;

public class ContaCorrente {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // --- FASE 1: LOGIN (Máximo de 3 tentativas) ---
        String usuarioCorreto = "admin";
        String senhaCorreta = "1234";
        boolean acessoPermitido = false;

        System.out.println("=== BEM-VINDO AO BANCO ===");
        
        for (int tentativa = 1; tentativa <= 3; tentativa++) {
            System.out.print("Usuário: ");
            String usuario = sc.next();
            System.out.print("Senha: ");
            String senha = sc.next();

            if (usuario.equals(usuarioCorreto) && senha.equals(senhaCorreta)) {
                acessoPermitido = true;
                System.out.println("\nAcesso liberado!");
                break; // Senha correta, quebra o laço e vai para o menu
            } else {
                if (tentativa < 3) {
                    System.out.println("Mensagem de Erro: Usuário ou senha incorretos. Tente novamente.\n");
                } else {
                    System.out.println("Atenção: Limite de 3 tentativas esgotado. Sistema encerrado.");
                }
            }
        }

        // Se o acesso não foi permitido após as 3 tentativas, encerra o programa
        if (!acessoPermitido) {
            sc.close();
            return; 
        }

        // --- FASE 2: MENU DA CONTA CORRENTE ---
        double saldo = 1000.0; // Saldo inicial para testes
        int opcao;

        do {
            System.out.println("\n===== CONTA CORRENTE =====");
            System.out.println("1 - Ver Saldo");
            System.out.println("2 - Sacar");
            System.out.println("3 - Depositar");
            System.out.println("4 - Sair");
            System.out.print("Escolha uma opção: ");
            
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("Saldo atual: R$ " + saldo);
                    break;
                case 2:
                    System.out.print("Digite o valor do saque: ");
                    double saque = sc.nextDouble();
                    if (saque <= 0) {
                        System.out.println("Valor inválido.");
                    } else if (saque > saldo) {
                        System.out.println("Saldo insuficiente.");
                    } else {
                        saldo -= saque;
                        System.out.println("Saque realizado com sucesso!");
                    }
                    break;
                case 3:
                    System.out.print("Digite o valor do depósito: ");
                    double deposito = sc.nextDouble();
                    if (deposito > 0) {
                        saldo += deposito;
                        System.out.println("Depósito realizado com sucesso!");
                    } else {
                        System.out.println("Valor inválido.");
                    }
                    break;
                case 4:
                    System.out.println("Encerrando a Conta Corrente. Até logo!");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 4);

        sc.close();
    }
}