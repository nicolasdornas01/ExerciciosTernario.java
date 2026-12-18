import java.util.Scanner;

public class ExerciciosTernario {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1 - positivo, negativo ou zero
        System.out.print("Digite um numero: ");
        int numero = sc.nextInt();
        String sinal = numero > 0 ? "Positivo" : numero < 0 ? "Negativo" : "Zero";
        System.out.println(sinal);

        // 2 - par ou impar
        System.out.print("Digite um numero: ");
        int n = sc.nextInt();
        System.out.println(n % 2 == 0 ? "Par" : "Impar");

        // 3 - maior numero
        System.out.print("Primeiro numero: ");
        int a = sc.nextInt();
        System.out.print("Segundo numero: ");
        int b = sc.nextInt();
        int maior = a > b ? a : b;
        System.out.println("Maior: " + maior);

        // 4 - maioridade
        System.out.print("Idade: ");
        int idade = sc.nextInt();
        System.out.println(idade >= 18 ? "Maior de idade" : "Menor de idade");

        // 5 - aprovado ou reprovado
        System.out.print("Nota: ");
        double nota = sc.nextDouble();
        System.out.println(nota >= 6 ? "Aprovado" : "Reprovado");

        // 6 - desconto acima de 100
        System.out.print("Valor da compra: ");
        double valor = sc.nextDouble();
        double desconto = valor > 100 ? valor * 0.10 : 0;
        System.out.println("Valor final: " + (valor - desconto));

        sc.close();
    }
}
