package view;

import java.util.Scanner;
import java.time.LocalDate;
import model.Receita;
import service.ControleFinanceiro;
import model.Despesa;

public class Menu {

    private Scanner scanner;
    private ControleFinanceiro controle;

    public Menu() {
        scanner = new Scanner(System.in);
        controle = new ControleFinanceiro();
    }



    private void adicionarReceita() {
        
    scanner.nextLine();

    System.out.print("Descrição: ");
    String descricao = scanner.nextLine();

    System.out.print("Valor: ");
    double valor = scanner.nextDouble();

    Receita receita = new Receita(
        descricao,
        valor,
        LocalDate.now()
    );
    controle.adicionarTransacao(receita);

    System.out.println("\nReceita cadastrada com sucesso!");
    }



    private void adicionarDespesa(){

        scanner.nextLine();

        System.out.println("Descrição: ");
        String descricao = scanner.nextLine();

        System.out.println("Valor: ");
        double valor = scanner.nextDouble();

        scanner.nextLine();

        System.out.println("Categoria: ");
        String categoria = scanner.nextLine();

        Despesa despesa = new Despesa(
            descricao,
            valor,
            LocalDate.now(),
            categoria
        );

        controle.adicionarTransacao(despesa);
        System.out.println("\nDespesa cadastrada com sucesso!");

    }


    private void mostrarSaldo() {

    double saldo = controle.calcularSaldo();

    System.out.println();
    System.out.println("Saldo atual: R$ " + saldo);

    }


    public void exibirMenu() {
        int opcao;

        do {
            System.out.println("\n===== CONTROLE FINANCEIRO =====");
            System.out.println("1 - Adicionar Receita");
            System.out.println("2 - Adicionar Despesa");
            System.out.println("3 - Listar Transações");
            System.out.println("4 - Ver Saldo");
            System.out.println("5 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    adicionarReceita();
                    break;
                case 2:
                    adicionarDespesa();
                    break;
                case 3:
                    controle.listarTransacaoes();
                    break;
                case 4:
                    mostrarSaldo();
                    break;
                case 5:
                    System.out.println("Encerrando Sistema...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 5);
            scanner.close();
    }
}
