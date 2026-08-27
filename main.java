import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Gerente gerente = new Gerente("rafael");
        Cliente cliente1 = new Cliente(
        "raafael", "12345678-99", "teste@gmail.com", "2006",
        new Conta(
        "000-1", "123-4", 1000));
        Cliente cliente2 = new Cliente(
        "zarg", "777666777-77", "equilibrio@gmail.com", "1766",
        new Conta(
        "000-1", "12345-6", 2000));
        gerente.adicionarCliente(cliente1);
        gerente.adicionarCliente(cliente2);

        boolean condicao = true;
        while (condicao) {
            System.out.println("----------Bem Vindo!-------------");
            System.out.println("1. Quantidade de clientes gerente.");
            System.out.println("2. Sacar.");
            System.out.println("3. Depositar.");
            System.out.println("4. Extrato.");
            System.out.println("5. Alterar Informacoes Cadastrais.");
            System.out.println("6. Sair.");
            Scanner scanner = new Scanner(System.in);
            System.out.println("Digite a opcao");
            int escolha = scanner.nextInt();
            switch (escolha) {
                case 1:
                    System.out.println("nome gerente: " + gerente.getName());
                    gerente.imprimir();
                    break;
                case 2:
                    System.out.println("Digite o valor de saque");
                    double valorSaque = scanner.nextDouble();
                    gerente.cliente().getConta().sacar(valorSaque);
                    System.out.println("Saldo Atual: " + gerente.getClientes().get(0).getConta().getSaldo());
                    break;
                case 3:
                    System.out.println("Digite o valor do deposito");
                    double valorDeposito = scanner.nextDouble();
                    gerente.cliente().getConta().depositar(valorDeposito);
                    System.out.println("Saldo Atual: " + gerente.getClientes().get(0).getConta().getSaldo());
                    break;
                case 4:
                    System.out.println("Saldo: " + gerente.getClientes().get(0).getConta().getSaldo());
                    break;
                case 5:
                    System.out.println("Email atual: " + gerente.getClientes().get(0).getEmail());
                    System.out.println("digite o seu novo email");
                    String novoEmail = scanner.next();
                    gerente.getClientes().get(0).setEmail(novoEmail);
                    System.out.println("email alterado");
                    System.out.println("novo email: " + gerente.getClientes().get(0).getEmail());
                case 6:
                    condicao = false;
                    System.out.println("saindooooo");
                default:
                    System.out.println("Digite uma opcao valida ");
                    break;
            }
        }
    }
}
