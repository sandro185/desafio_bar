package main.java;

import java.util.Scanner;

import main.java.model.Bill;

public class Main {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		// Instância de Classes
		Bill bill = new Bill();
		
		// Entrada de Dados
		System.out.print("Sexo: ");
		bill.gender = scanner.next().charAt(0);
		System.out.print("qtd Cerveja: ");
		bill.beer = scanner.nextInt();
		System.out.print("qtd refrigerante: ");
		bill.softDrink = scanner.nextInt();
		System.out.print("qtd espeto: ");
		bill.barbecue = scanner.nextInt();
		
		// Chamada de Métodos
		double consumo = bill.feeding();
		double couvert = bill.cover();
		double ingresso = bill.ticket();
		double total = bill.total();
		
		// Saída de Dados
		System.out.print("\nRELATÓRIO\n");
		System.out.printf("Consumo: R$ %.2f\n", consumo);
		if (bill.feeding() > 30) {
			System.out.print("Isento de Couvert\n");
		} else {
			System.out.printf("Couvert: R$ %.2f\n", couvert);
		}
		System.out.printf("Ingresso: R$ %.2f\n\n", ingresso);
		System.out.printf("Total: R$ %.2f", total);
		
		scanner.close();

	}

}
