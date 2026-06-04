package applications;

import entities.classes.hotel.*;
import entities.classes.pagamento.*;
import entities.enums.*;
import java.util.Scanner;

public class Menu {
    Scanner sc = new Scanner(System.in);
    Reserva res = new Reserva();
    Pagamento pag = new Pagamento();

    public void menuPrincipal() {
        char resp;
        do {
            System.out.println("==============\nO que gostaria de fazer?\n1- Realizar reserva\n2- Sair\n==============");
            resp = sc.next().charAt(0);
            sc.nextLine();

            if (resp == '1') {
                System.out.println(RespostasMenu.ABRINDO_RESERVAS);
                menuReservas();
            } else if (resp == '2') {
                System.out.println(RespostasMenu.SAINDO);
            } else {
                System.out.println(RespostasMenu.OPCAO_INVALIDA);
            }
        } while (resp != '2');
    }

    public void menuReservas() {
        String cidade;
        do {
            System.out.println("==============\nNossa rede possui hoteis em: Sao Paulo, Rio de Janeiro, Salvador e Gramado\nDigite a cidade:");
            cidade = sc.nextLine();
            if (!cidade.equalsIgnoreCase("Sao Paulo") && !cidade.equalsIgnoreCase("Rio de Janeiro") && !cidade.equalsIgnoreCase("Salvador") && !cidade.equalsIgnoreCase("Gramado")) {
                System.out.println(RespostasMenu.OPCAO_INVALIDA);
            }
        } while (!cidade.equalsIgnoreCase("Sao Paulo") && !cidade.equalsIgnoreCase("Rio de Janeiro") && !cidade.equalsIgnoreCase("Salvador") && !cidade.equalsIgnoreCase("Gramado"));

        System.out.println("Data de Check In (Ano Mes Dia):");
        int aI = sc.nextInt(), mI = sc.nextInt(), dI = sc.nextInt();
        System.out.println("Data de Check Out (Ano Mes Dia):");
        int aO = sc.nextInt(), mO = sc.nextInt(), dO = sc.nextInt();
        System.out.println("Quantidade de hospedes:");
        int qtd = sc.nextInt();

        System.out.println("==============\n" + res.exibirQuartos(cidade) + "Digite o quarto desejado:");
        int quarto = sc.nextInt();

        Hospede h = new Hospede(cidade, res.converterHorario(aI, mI, dI), res.converterHorario(aO, mO, dO), qtd, quarto);
        menuPagamento(h);
    }

    public void menuPagamento(Hospede h) {
        System.out.println("Reserva selecionada:\n" + h.toString());
        System.out.printf("==============\nValor: R$%.2f%nSelecione a forma:\n1- PIX\n2- Cartao%n", pag.valorFinal(h));
        char forma;

        do {
            forma = sc.next().charAt(0);
            sc.nextLine();
            if (forma == '1') {
                Pix pix = new Pix();
                System.out.println("==============\n" + pix.toString() + "\nAperte ENTER para confirmar.");
                sc.nextLine();
                System.out.println(Pagamentos.PIX_CONFIRMADO);
                System.out.println(res.realizarReserva(h) ? Reservas.RESERVA_REALIZADA : Reservas.ERRO_NA_RESERVA);
            } else if (forma == '2') {
                System.out.println("==============\nDigite o numero do cartao:");
                Cartao cartao = new Cartao(sc.nextLine());
                if (cartao.verificarCartao()) {
                    System.out.println(Pagamentos.CARTAO_CONFIRMADO);
                    System.out.println(res.realizarReserva(h) ? Reservas.RESERVA_REALIZADA : Reservas.ERRO_NA_RESERVA);
                } else {
                    System.out.println(Pagamentos.CARTAO_INVALIDO);
                }
            } else {
                System.out.println(RespostasMenu.OPCAO_INVALIDA);
            }
        } while (forma != '1' && forma != '2');
    }
}