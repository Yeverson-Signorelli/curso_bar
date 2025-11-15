package desafio_bar;

import java.util.Locale;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Sexo: ");
        char sexo = sc.next().toUpperCase().charAt(0);

        System.out.print("Quantidade de cervejas: ");
        int cervejas = sc.nextInt();

        System.out.print("Quantidade de refrigerantes: ");
        int refrigerantes = sc.nextInt();

        System.out.print("Quantidade de espetinhos: ");
        int espetinhos = sc.nextInt();

        Bar cliente = new Bar(sexo, cervejas, refrigerantes, espetinhos);

        double consumo = cliente.calcularConsumo();
        double couvert = cliente.calcularCouvert();
        double ingresso = cliente.calcularIngresso();
        double total = cliente.calcularTotal();

        System.out.println("RELATÓRIO:");
        System.out.printf("Consumo = R$ %.2f%n", consumo);

        if (couvert == 0.0) {
            System.out.println("Isento de Couvert");
        } else {
            System.out.printf("Couvert = R$ %.2f%n", couvert);
        }

        System.out.printf("Ingresso = R$ %.2f%n", ingresso);
        System.out.printf("Valor a pagar = R$ %.2f%n", total);

        sc.close();
    }
}

