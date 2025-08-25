package model;

import java.util.ArrayList;
import java.util.List;

public class Calculator {

	private List<String> results;

	public Calculator() {
		results = new ArrayList<String>();
	}

	public double sum(double num1, double num2) {
		double sum = num1 + num2;
		saveOperation(num1, "+", num2, sum);
		return sum;
	}

	public double sub(double num1, double num2) {
		double sub = num1 - num2;
		saveOperation(num1, "-", num2, sub);
		return sub;
	}

	public double mult(double num1, double num2) {
		double mult = num1 * num2;
		saveOperation(num1, "*", num2, mult);
		return mult;
	}

	public double div(double num1, double num2) {
		if (num1 <= 0 || num2 <= 0)
			throw new IllegalArgumentException("O numero não pode ser 0 ou negativo");
		double div = num1 / num2;
		saveOperation(num1, "/", num2, div);
		return div;
	}

	public int resto(int num1, int num2) {
		if (num1 <= 0 || num2 <= 0)
			throw new IllegalArgumentException("O numero não pode ser 0 ou negativo");
		int resto = num1 % num2;
		saveOperation(num1, "%", num2, resto);
		return resto;
	}

	public int fat(int n) {
		if (n < 0) {
			throw new IllegalArgumentException("Não existe fatorial para números negativos.");
		}
		int fatorial = 1;
		for (int i = 1; i <= n; i++) {
			fatorial *= i;
		}
		fatOperations("Fatorial", n, fatorial);
		return fatorial;
	}

	public String binary(int num) {
		String  binary = "";
		if (num <0)
			throw new IllegalArgumentException("O numero não pode ser negativo");
		if(num ==0) {
			System.out.println("Convertendo fica: 0"); 
			}
		int original = num;
		while(num > 0) {
			int resto = num % 2;
			binary = resto + binary;
			num = num / 2;
		}
		operations("Binário", original, binary);
		return binary;
	}
	
	public String hex(int hexa) {
		if (hexa <0)
			throw new IllegalArgumentException("O numero não pode ser negativo");
		if(hexa ==0) {
			System.out.println("Convertendo fica: 0"); 
			}
		String hexadecimal = "";
		int original = hexa;
		char[] digitos = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
		while(hexa > 0) {
			int resto = hexa % 16;
			hexadecimal = digitos[resto] + hexadecimal;
			hexa = hexa / 16;
		}
		operations("hexadecimal", original, hexadecimal);
		return hexadecimal;
	}
	
	public void percen(double num, double per) {
		double resul = (per * num)/100;
		System.out.printf("Acrecimo do percentual: "+(num+resul));
		System.out.printf("\nDescontando o percentual: "+(num-resul));
		System.out.printf("\nValor do percentual equivalente ao preço: "+resul);
		saveOperation(per, "porcento de", num, resul);
		return;
	}

	public List<String> getResults() {
		return results;
	}

	public void saveOperation(double num1, String operation, double num2, double result) {
		String operationStr = String.format("%.2f %s %.2f = %.2f", num1, operation, num2, result);
		results.add(operationStr);
	}
	
	public void operations(String op, int num, String resul) {
		String operationStr2 = String.format("%s de %d: %s\n", op, num, resul);
		results.add(operationStr2);
	}
	
	public void fatOperations(String op, int num, int resul) {
		String operationStr3 = String.format("%s de %d: %d\n", op, num, resul);
		results.add(operationStr3);
		}
}
