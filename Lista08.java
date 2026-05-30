import java.util.Scanner;

public class Lista08 {

    // Exercício 1
    public static void imprimirPadrao1(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(i + " ");
            }
            System.out.println();
        }
    }

    // Exercício 2
    public static void imprimirPadrao2(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }

    // Exercício 3
    public static int somaTres(int a, int b, int c) {
        return a + b + c;
    }

    // Exercício 4
    public static char verificarNumero(int num) {
        if (num > 0) {
            return 'P';
        } else {
            return 'N';
        }
    }

    // Exercício 5
    public static double somaImposto(double taxaImposto, double custo) {
        return custo + (custo * taxaImposto / 100);
    }

    // Exercício 6
    public static int converterHora(int hora24, char[] periodo) {

        if (hora24 == 0) {
            periodo[0] = 'A';
            return 12;
        } else if (hora24 < 12) {
            periodo[0] = 'A';
            return hora24;
        } else if (hora24 == 12) {
            periodo[0] = 'P';
            return 12;
        } else {
            periodo[0] = 'P';
            return hora24 - 12;
        }
    }

    public static void exibirHora(int hora, int minuto, char periodo) {
        System.out.printf("%d:%02d %s.M%n",
                hora,
                minuto,
                periodo == 'A' ? "A" : "P");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Exercício 1
        System.out.println("EXERCICIO 1");
        System.out.print("Digite um valor para n: ");
        int n1 = sc.nextInt();
        imprimirPadrao1(n1);

        // Exercício 2
        System.out.println("\nEXERCICIO 2");
        System.out.print("Digite um valor para n: ");
        int n2 = sc.nextInt();
        imprimirPadrao2(n2);

        // Exercício 3
        System.out.println("\nEXERCICIO 3");
        System.out.print("Digite o primeiro número: ");
        int a = sc.nextInt();

        System.out.print("Digite o segundo número: ");
        int b = sc.nextInt();

        System.out.print("Digite o terceiro número: ");
        int c = sc.nextInt();

        System.out.println("Soma = " + somaTres(a, b, c));

        // Exercício 4
        System.out.println("\nEXERCICIO 4");
        System.out.print("Digite um número: ");
        int num = sc.nextInt();

        System.out.println("Resultado: " + verificarNumero(num));

        // Exercício 5
        System.out.println("\nEXERCICIO 5");
        System.out.print("Digite a taxa de imposto: ");
        double taxa = sc.nextDouble();

        System.out.print("Digite o custo do produto: ");
        double custo = sc.nextDouble();

        System.out.println("Valor com imposto: " + somaImposto(taxa, custo));

        // Exercício 6
        System.out.println("\nEXERCICIO 6");

        char continuar;

        do {

            System.out.print("Digite a hora (0-23): ");
            int hora24 = sc.nextInt();

            System.out.print("Digite os minutos: ");
            int minuto = sc.nextInt();

            char[] periodo = new char[1];

            int hora12 = converterHora(hora24, periodo);

            exibirHora(hora12, minuto, periodo[0]);

            System.out.print("Deseja continuar? (S/N): ");
            continuar = sc.next().toUpperCase().charAt(0);

        } while (continuar == 'S');

        sc.close();
    }
}