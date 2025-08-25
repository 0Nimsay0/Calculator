package view;
import java.util.Scanner;
import model.Calculator;

public class Main {

    public static int program(Scanner leia) {
        System.out.println("\nQual operação deseja realizar?");
        System.out.println("0 - Sair");
        System.out.println("1 - Soma");
        System.out.println("2 - Subtração");
        System.out.println("3 - Multiplicação");
        System.out.println("4 - Divisão");
        System.out.println("5 - Resto da Divisão");
        System.out.println("6 - Fatorial");
        System.out.println("7 - Decimal para Binário");
        System.out.println("8 - Decimal para Hexadecimal");
        System.out.println("9 - Percentual");
        System.out.println("10 - Historico de Operações");
        System.out.print("Escolha uma opção: ");
        return leia.nextInt();
    }

    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);
        Calculator calc = new Calculator();
        int opc;

        do {
            opc = program(leia);
            switch (opc) {
                case 1:
                    System.out.println("Informe o primeiro número: ");
                    int num1 = leia.nextInt();
                    System.out.println("Informe o segundo número: ");
                    int num2 = leia.nextInt();
                    System.out.println("Resposta: "+calc.sum(num1, num2));
                    break;
                case 2:
                    System.out.println("Informe o primeiro número: ");
                    num1 = leia.nextInt();
                    System.out.println("Informe o segundo número: ");
                    num2 = leia.nextInt();
                    System.out.println("Resposta: "+calc.sub(num1, num2));
                    break;
                case 3:
                    System.out.println("Informe o primeiro número: ");
                    num1 = leia.nextInt();
                    System.out.println("Informe o segundo número: ");
                    num2 = leia.nextInt();
                    System.out.println("Resposta: "+calc.mult(num1, num2));
                    break;
                case 4:
                    System.out.println("Informe o primeiro número: ");
                    num1 = leia.nextInt();
                    System.out.println("Informe o segundo número: ");
                    num2 = leia.nextInt();
                    System.out.println("Resposta: "+calc.div(num1, num2) ); 
                    break;
                case 5:
                    System.out.println("Informe o primeiro número: ");
                    num1 = leia.nextInt();
                    System.out.println("Informe o segundo número: ");
                    num2 = leia.nextInt();
                    System.out.println("Resposta: "+calc.resto(num1, num2) ); 
                    break;
                case 6:
                    System.out.println("Informe um numero para calcular fatorial ");
                    num1 = leia.nextInt();
                   System.out.println("Resposta: "+calc.fat(num1));
                    break;
                case 7:
                    System.out.println("Informe o numero para conversão em binário: ");
                    num1 = leia.nextInt();
                   System.out.println("Resposta: "+calc.binary(num1));
                    break;
                case 8:
                    System.out.println("Informe o numero para conversão em hexadecimal: ");
                    num1 = leia.nextInt();
                   System.out.println("Resposta: "+calc.hex(num1));
                    break;
                case 9:
                    System.out.println("Informe o valor ");
                    num1 = leia.nextInt();
                    System.out.println("Informe a porcentagem ");
                    num2 = leia.nextInt();
                    calc.percen(num1, num2);
                    break;
                case 10:
                	System.out.println(calc.getResults());
                
                case 0:
                    System.out.println("Encerrando o programa.");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
                    
            }
            
        } while (opc != 0);

        leia.close();
    }
}
