package aula01;

import java.util.Scanner;

public class agoradacerto {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner ler = new Scanner(System.in);
				String nome;
		int idade;
System.out.println("escreva seu nome");
nome = ler.next();
System.out.println("escreva sua idade");
idade = ler.nextInt();
 
System.out.println("seu nome é "+ nome +"e sua idade é "+ idade);
ler.close();

	}

}
