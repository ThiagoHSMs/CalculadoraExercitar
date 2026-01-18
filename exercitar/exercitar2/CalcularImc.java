import java.util.Scanner;
import java.util.Locale;

public class AppIMC {

    public static void main(String[] args) {
        // Locale.US permite usar ponto (.) em vez de vírgula (,) nos números decimais
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);
        boolean rodando = true;

        System.out.println("=== SISTEMA DE SAUDE - CALCULO DE IMC ===");

        while (rodando) {
            System.out.println("\n--- Nova Consulta ---");
            
            System.out.print("Digite o peso em kg (ex: 70.5): ");
            double peso = sc.nextDouble();

            System.out.print("Digite a altura em metros (ex: 1.75): ");
            double altura = sc.nextDouble();

            // Chamada dos métodos
            double imc = calcularIMC(peso, altura);
            String resultado = classificarIMC(imc);

            // Exibição formatada
            System.out.printf("\nRESULTADO:");
            System.out.printf("\nIMC: %.2f", imc);
            System.out.println("\nStatus: " + resultado);

            // Pergunta para continuar ou sair
            System.out.print("\nDeseja calcular outro IMC? (S/N): ");
            char resposta = sc.next().toUpperCase().charAt(0);

            if (resposta == 'N') {
                rodando = false;
                System.out.println("\nEncerrando o sistema... Ate logo!");
            }
        }

        sc.close();
    }

    // Método para calcular (Lógica separada)
    public static double calcularIMC(double peso, double altura) {
        return peso / (altura * altura);
    }

    // Método para classificar (Lógica separada)
    public static String classificarIMC(double imc) {
        if (imc < 18.5) return "Abaixo do peso";
        if (imc < 25.0) return "Peso ideal (Parabens!)";
        if (imc < 30.0) return "Levemente acima do peso";
        if (imc < 35.0) return "Obesidade Grau I";
        if (imc < 40.0) return "Obesidade Grau II (Severa)";
        return "Obesidade Grau III (Morbida)";
    }
}