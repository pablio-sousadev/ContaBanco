import java.util.Scanner;

public class ContaTerminal {
    public static void main(String[] args) throws InterruptedException {

        Scanner sc = new Scanner(System.in);
        System.out.println("Ola, sou um programa que simula uma conta bancaria via terminal/console.");
        Thread.sleep(3000);

        System.out.println("Para isso vou precisar que voce informe alguns dados.");
        Thread.sleep(3000);

        System.out.println("Digite seu nome completo: ");
        String nome = sc.nextLine();

        System.out.println("Peco para que informe sua Agencia: ");
        String agencia = sc.next();
        sc.nextLine();

        System.out.println("Agora informe seu numero da conta: ");
        int numero = sc.nextInt();
        sc.nextLine();

        System.out.println("Agora informe o saldo da conta: ");
        double saldo = sc.nextDouble();

        System.out.println("Olá " + nome + " obrigado por criar uma conta em nosso banco, sua agência é "
                + agencia + " conta: " + numero + " e seu saldo e de " + saldo + " R$ já está disponível para saque.");

    }
}