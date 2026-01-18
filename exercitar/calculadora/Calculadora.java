
import java.util.Scanner;


public class Calculadora {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        boolean continuar = true;


        while (continuar){
            System.out.println("\n--- Nova Operacao ---");    

        System.out.println("Digite o primeiro numero");
        double num1 = sc.nextDouble();
         
        System.out.println("Digite o operador (+, -, *, /): ");
        char operador = sc.next().charAt(0);

        System.out.println("Digite o segundo numero");
        double num2 = sc.nextDouble();

        double resultado = 0;
        boolean operacaoValida = true;

        switch (operador){
            case '+':
                resultado = num1 + num2;
                break;
            case '-':
                resultado = num1 - num2;
                break;
            case '*':
                resultado = num1 * num2;
                break;
            case '/':
                if(num1 != 0){
                    resultado = num1 / num2;
                break;
                } else {
                    System.out.println("Divisao impossivel por 0!");
                    operacaoValida = false;
                }    
                break;
                default:
                    System.out.println("Operador invalido");
                    operacaoValida = false;
                    break;        

        }

        if (operacaoValida){
            System.out.println("Resultado: " + resultado);
        }    

        System.out.println("\n Deseja realizar outra conta? (S/N)");
        char resposta = sc.next().toUpperCase().charAt(0);

        if (resposta == 'N'){
            continuar = false;
            System.out.println("Calculadora encerrada!"); 
        }
    

        }
    sc.close();
    }
}