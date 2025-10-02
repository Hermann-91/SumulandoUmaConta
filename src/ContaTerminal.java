import java.util.Scanner;
public class ContaTerminal {
    public static void main(String[] args) throws Exception {
        int numeroConta;
        String agencia;
        String nomeCliente;
        Double saldo;

        Scanner scanner = new Scanner(System.in);
        System.out.println("Por favor, digite o número da conta:");
        numeroConta = scanner.nextInt();

        System.out.println("Por favor, digite o número da agência:");
        agencia = scanner.next();
        
        System.out.println("Por favor, digite o seu nome:");
        nomeCliente = scanner.next();

        System.out.println("Por favor, digite o saldo:");
        saldo = scanner.nextDouble();
        
        System.out.println("Olá " + nomeCliente + ", obrigado por criar uma conta em nosso banco!");
        System.out.println("Seu número de conta é: " + numeroConta);
        System.out.println("Sua agência é: " + agencia);
        System.out.println("Seu saldo é: " + saldo);
    }
}
