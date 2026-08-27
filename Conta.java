public class Conta {
    private String agencia;
    private String conta;
    private double saldo;
    public Conta(String agencia, String conta, double saldo) {
        this.agencia = agencia;
        this.conta = conta;
        this.saldo = saldo;
    }
    public String getAgencia() {
        return agencia;
    }
    public String getConta() {
        return conta;
    }
    public double getSaldo() {
        return saldo;
    }
    public void sacar(double saque){
        if (saque <= 0) {
            System.out.println("saque invalido");
            return;
        }
        if (saldo >= saque) {
            saldo -= saque;
            System.out.println("saque realizado com sucesso");
        } else {
            System.out.println("saldo insuficiente");
        }
        return;
    }
    public void depositar(double deposito){
        if (deposito > 0 ) {
            saldo += deposito;
            System.out.println("deposito realizado com sucesso");
        } else {
            System.out.println("deposito invalido");
        }
        return;
    }


    
}
