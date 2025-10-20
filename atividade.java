package aula1;

import java.util.Scanner;

public class atividade {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Digite a nota do aluno: ");
		int nota = sc.nextInt();
		
		if(nota >= 9) {
			System.out.print("Excelente");
		}else if(nota >= 7) {
			System.out.print("Bom");
		}else if(nota >= 5) {
			System.out.print("Regular");
		}
		else {
			System.out.print("Reprovado");
		}
		sc.close();
	}
}
